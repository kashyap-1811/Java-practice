package multithreading.custom.executor;

/**
 * Lifecycle states of a {@link Task} as it moves through {@link CustomExecutor}.
 */
public enum TaskStatus {
    SUBMITTED,
    QUEUED,
    RUNNING,
    FINISHED,
    FAILED,
    REJECTED
}
