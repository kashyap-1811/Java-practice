# Custom Thread Pool Executor (LLD Capstone)

A lightweight, from-scratch **Custom Thread Pool Executor** in Java to understand how Executor Service, thread pools, bounded task queues, graceful shutdown, and concurrent metrics work under the hood.

---

## 1. Problem Statement & Requirements

### The problem is to create a CustomExecutor service java implementation.

### Functional Requirements
- Configurable number of worker threads (default: `3`).
- Configurable bounded task queue (default: `5`).
- Thread-safe task submission from multiple producers.
- Immediate task rejection when the queue is full (`REJECTED` status).
- Worker threads continuously pick and execute tasks without busy-waiting.
- Two shutdown modes:
  - **Graceful (`close()`):** Stop accepting new tasks, finish all queued/running tasks, then exit.
  - **Immediate (`closeNow()`):** Stop accepting new tasks and interrupt workers immediately.
- Thread-safe execution metrics (submitted, finished, failed, rejected, active).

### Key Concurrency Scenarios Handled
| Scenario | Behaviour |
| --- | --- |
| Queue is empty | Workers block on `take()` with zero CPU spin |
| Queue has space | Task is marked `QUEUED` and enqueued via `offer()` |
| Queue is full | Task is marked `REJECTED` immediately (Abort policy) |
| Task throws `RuntimeException` | Task marked `FAILED`; worker catches it and stays alive |
| Graceful shutdown (`close()`) | New submissions throw `RejectedExecutionException`; `POISON-PILL` tasks drain pending work before workers exit |
| Immediate shutdown (`closeNow()`) | Workers are interrupted via `thread.interrupt()` |

---

## 2. Low-Level Design (Architecture)

```text
Client (Main)
   │
   ▼  submit(Task) / close() / awaitTermination()
CustomExecutor ──────────▶ ExecutorStats (AtomicInteger counters)
   │                             ▲
   │ owns                        │ updates finished / failed / rejected
   ▼                             │
TaskQueue (ArrayBlockingQueue) ◀─┴── Worker-1 .. Worker-N (Thread)
                                          │
                                          ▼ executes
                                        Task (Runnable)
```

### Class Responsibilities

| Class / Enum | Responsibility |
| --- | --- |
| [`CustomExecutor`] | Public API & pool coordinator (`submit()`, `close()`, `closeNow()`, `awaitTermination()`, `getStats()`). |
| [`Worker`]| Wraps a `Thread` that loops on `queue.take()`, runs tasks, handles `RuntimeException` and `InterruptedException`, and exits on `POISON-PILL`. |
| [`TaskQueue`] | Bounded queue wrapper around `BlockingQueue<Task>` (`ArrayBlockingQueue`) providing `offer()`, `put()`, and `take()`. |
| [`Task`] | `Runnable` job with `UUID`, `taskName`, `TaskStatus`, simulated work (`Thread.sleep`), and simulated random failures. |
| [`TaskStatus`] | Lifecycle enum: `SUBMITTED`, `QUEUED`, `RUNNING`, `FINISHED`, `FAILED`, `REJECTED`. |
| [`ExecutorStats`] | Lock-free metrics using `AtomicInteger` (`totalSubmittedTask`, `activeTasks`, `finishedTasks`, `failedTasks`, `rejectedTasks`). |
| [`Main`] | Driver that configures a pool `(3, 5)`, submits `15` tasks, shuts down gracefully, waits for completion, and prints stats. |

---

## 3. Workflow

### A. Task Submission (`CustomExecutor.submit`)
1. Client (`Main`) calls `executor.submit(task)`.
2. **If `closed == true`:** Immediately throws `RejectedExecutionException`.
3. **Else (`closed == false`):**
   - `ExecutorStats.incrementActive()` increments `totalSubmittedTask` and `activeTasks`.
   - `TaskQueue.offer(task)` sets task status to `QUEUED` and attempts `queue.offer(task)`:
     - **If queue has space:** Returns `true` (task waits in FIFO order for a worker).
     - **Else (queue is full):** Sets task status to `REJECTED`, calls `ExecutorStats.incrementRejected()`, and returns `false`.
   - `ExecutorStats.decrementActive()` runs and `submit()` returns the result (`true` / `false`).

### B. Worker Execution (`Worker.start`)
Each worker runs a `while (running)` loop:
1. Calls `queue.take()` (blocks with 0% CPU until a task arrives).
   - **If `InterruptedException`:** Breaks out of the loop and exits (e.g., during `closeNow()`).
2. **If `task == null`:** `continue` to next iteration.
3. **If `task.getTaskName().equals("POISON-PILL")`:** Breaks out of the loop and exits gracefully.
4. **Else (valid task):**
   - Sets task status to `RUNNING` and calls `task.run()`:
     - **If `task.run()` throws `RuntimeException`:** Sets task status to `FAILED`, calls `ExecutorStats.incrementFailed()`, and `continue`s (worker stays alive).
     - **Else (completes normally):** Sets task status to `FINISHED` and calls `ExecutorStats.incrementFinished()`.

### C. Shutdown (`close` vs `closeNow`)
- **Graceful Shutdown (`close()` + `awaitTermination()`):**
  1. `close()` sets `closed = true` (blocks new submissions) and inserts `workerCount` `POISON-PILL` tasks via `TaskQueue.put()`.
  2. Workers finish all previously queued tasks in FIFO order, then exit when they pick up a `POISON-PILL`.
  3. `awaitTermination()` calls `thread.join()` on every worker so `Main` waits before printing `executor.getStats()`.
- **Immediate Shutdown (`closeNow()`):**
  1. Calls `worker.stop()` on all workers (`running = false` and `thread.interrupt()`), waking any blocked/sleeping workers so they exit immediately.
  2. Sets `closed = true`.

---

## 4. Java Concurrency Primitives Used

- **`BlockingQueue<Task>` (`ArrayBlockingQueue`):** Thread-safe bounded FIFO queue with non-blocking `offer()` (for immediate rejection), blocking `take()` (for idle workers), and blocking `put()` (for poison pills).
- **`Thread` methods:**
  - `thread.start()` to launch each worker.
  - `thread.interrupt()` in `closeNow()` / `Worker.stop()` to wake/stop blocked threads.
  - `thread.join()` in `awaitTermination()` to wait for worker termination.
  - `Thread.currentThread().interrupt()` to preserve interrupt status when catching `InterruptedException`.
- **`Runnable`:** Standard contract implemented by `Task`.
- **`AtomicInteger`:** Thread-safe, lock-free counters in `ExecutorStats`.
- **`RejectedExecutionException`:** Standard exception thrown when submitting after shutdown.

---

## 5. How to Run

From the repository root:

```bash
javac -d out multithreading/custom/executor/*.java
java -cp out multithreading.custom.executor.Main
```

---

## 6. Future Enhancements

- Accept generic `Runnable` / `Callable<T>` and return a custom `Future<T>`.

---

## 7. Coding Standards Improvements

Aligned with [Core_Java_Coding_Standards.pdf]:
- **Formatting (Section 6.3):** Added braces to all single-line `if`/`for` blocks and enforced one statement per line.
- **Constants & Ordering (Sections 3.1, 3.5, 6.3):** Extracted `DEFAULT_WORKER_COUNT = 3` and `DEFAULT_QUEUE_CAPACITY = 5`, and moved `static final` constants (`POISON_PILL`) to the top of `CustomExecutor`.
- **Encapsulation (Section 4, S1104):** Made `CustomExecutor.executorStats` `private final` and passed `ExecutorStats` directly to `Worker` and `TaskQueue`.
- **Exceptions & Interrupts (Section 11, S112, S2142):** Replaced generic `RuntimeException` with `IllegalStateException` in `Task`/`Worker`, replaced recursive `TaskQueue.put()` retry with a loop, and restored `Thread.currentThread().interrupt()` on `InterruptedException`.
