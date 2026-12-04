
import java.util.Random;

public class BankTransactionSystem {

    // Bank Account class
    static class BankAccount {

        private int balance = 10000;

        // Synchronized deposit method
        public synchronized void deposit(int amount) {

            balance += amount;

            System.out.println(
                Thread.currentThread().getName()
                + " deposited Rs. " + amount
                + " | Balance: Rs. " + balance
            );
        }

        // Synchronized withdrawal method
        public synchronized void withdraw(int amount) {

            if (balance >= amount) {

                balance -= amount;

                System.out.println(
                    Thread.currentThread().getName()
                    + " withdrew Rs. " + amount
                    + " | Balance: Rs. " + balance
                );

            } else {

                System.out.println(
                    Thread.currentThread().getName()
                    + " attempted to withdraw Rs. " + amount
                    + " | Insufficient balance!"
                    + " | Balance: Rs. " + balance
                );
            }
        }

        // Synchronized method to read balance
        public synchronized int getBalance() {

            return balance;
        }
    }

    // Client class representing each bank customer
    static class Client implements Runnable {

        private BankAccount account;
        private Random random = new Random();

        Client(BankAccount account) {

            this.account = account;
        }

        @Override
        public void run() {

            // Each client performs 5 transactions
            for (int i = 1; i <= 5; i++) {

                // Generate a random transaction amount
                int amount = random.nextInt(901) + 100;

                // Randomly choose deposit or withdrawal
                if (random.nextBoolean()) {

                    account.deposit(amount);

                } else {

                    account.withdraw(amount);
                }

                try {

                    Thread.sleep(100);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {

        // Creating one shared bank account
        BankAccount account = new BankAccount();

        System.out.println(
            "Initial Balance: Rs. " + account.getBalance()
        );

        // Creating three client threads
        Thread client1 = new Thread(
            new Client(account), "Client 1"
        );

        Thread client2 = new Thread(
            new Client(account), "Client 2"
        );

        Thread client3 = new Thread(
            new Client(account), "Client 3"
        );

        // Starting all client threads
        client1.start();
        client2.start();
        client3.start();

        // Waiting for all transactions to finish
        try {

            client1.join();
            client2.join();
            client3.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;
        }

        // Displaying final account balance
        System.out.println("\nAll transactions completed.");

        System.out.println(
            "Final Account Balance: Rs. "
            + account.getBalance()
        );
    }
}