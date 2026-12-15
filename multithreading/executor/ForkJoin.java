package multithreading.executor;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class SubTask extends RecursiveTask<Integer> {
    int[] arr;
    int start;
    int end;

    SubTask(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start <= 2) {
            int sum = 0;
            for (int i = start; i < end; i++) {
                sum += arr[i];
            }
            return sum;
        }

        int mid = (start + end) / 2;

        SubTask left = new SubTask(arr, start, mid);
        SubTask right = new SubTask(arr, mid, end);

        left.fork();

        int rightResult = right.compute();
        int leftResult = left.join();

        return leftResult + rightResult;
    }
}

public class ForkJoin {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        ForkJoinPool pool = new ForkJoinPool();

        SubTask task = new SubTask(arr, 0, arr.length);

        int result = pool.submit(task).join();
        System.out.println(result);

        pool.shutdown();
    }
}
