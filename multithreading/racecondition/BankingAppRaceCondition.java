package multithreading.racecondition;

class BankingApp {
    private int balance;

    public BankingApp(int balance) {
        this.balance = balance;
    }

    public synchronized boolean withdraw(int amount) {
        if (balance >= amount) {
            // simulating process break
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }

            balance -= amount;
            System.out.println(
                    Thread.currentThread().getName() + " withdrew ₹" + amount
            );
            return true;
        }

        System.out.println(
                Thread.currentThread().getName() + " - Insufficient balance"
        );

        return false;
    }

    public int getBalance() {
        return balance;
    }
}

public class BankingAppRaceCondition {
    public static void main(String[] args) throws InterruptedException {
        int accountBalance = 3000;
        BankingApp bankingApp = new BankingApp(accountBalance);

        int threadCount = 5;
        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(() -> {
                bankingApp.withdraw(1000);
            });

            threads[i].start();
        }

        for (Thread t : threads)
            t.join();

        System.out.println("Final Balance: " + bankingApp.getBalance());
        System.out.println("Final Balance Should be: " + (accountBalance - threadCount * 1000));
    }
}
