package multithreading.methods;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

record Person(String name, int age) {
}

public class ConcurrentFileProcessing {
    private static final int THREAD_COUNT = 5;

    public static void main(String[] args) throws IOException, InterruptedException {
        // 1. Read CSV
        List<String> lines = Files.readAllLines(Path.of("multithreading/methods/people.csv"));

        List<Person> people = new ArrayList<>();

        // 2. Load data in memory, skip header
        for (int i = 1; i < lines.size(); i++) {
            String[] data = lines.get(i).split(",");

            Person person = new Person(data[0], Integer.parseInt(data[1]));
            people.add(person);
        }

        // 2. Divide records into 5 chunks
        List<List<Person>> chunks = new ArrayList<>();

        for (int i = 0; i < THREAD_COUNT; i++) {
            chunks.add(new ArrayList<>());
        }

        for (int i = 0; i < people.size(); i++) {
            chunks.get(i / 20).add(people.get(i));
        }

        // 3. Thread-safe duplicate detection
        Set<String> processedRecords = ConcurrentHashMap.newKeySet();

        // 4. Create and start threads
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < THREAD_COUNT; i++) {

            Thread thread = getThread(chunks, i, processedRecords);

            threads.add(thread);
            thread.start();
        }

        // 5. Wait for all threads
        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("\nAll threads completed!");
        System.out.println("Unique records: " + processedRecords.size());
        System.out.println("Total records: " + people.size());
        System.out.println(
                "Duplicate records: "
                        + (people.size() - processedRecords.size())
        );
    }

    private static Thread getThread(List<List<Person>> chunks, int i, Set<String> processedRecords) {
        List<Person> chunk = chunks.get(i);

        Thread thread = new Thread(() -> {

            for (Person person : chunk) {
                String key = person.name() + "|" + person.age();

                if (!processedRecords.add(key)) {
                    System.out.println(
                            "DUPLICATE FOUND: " + person
                    );
                }

                System.out.printf(
                        "[%s] Processing: Name=%s, Age=%d%n",
                        Thread.currentThread().getName(),
                        person.name(),
                        person.age()
                );

                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

        }, "Worker-" + (i + 1));
        return thread;
    }
}
