package multithreading.executor;

import java.util.List;

public class ParallelStream {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6);

        int result = list.parallelStream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(result);
    }
}
