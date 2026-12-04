
public class ThreadSynchronization {

    // Shared counter
    private static int counter = 0;

    // Synchronized method to increment the counter
    public static synchronized void incrementCounter() {

        counter++;
    }

    // Runnable class for the threads
    static class CounterTask implements Runnable {

        @Override
        public void run() {

            // Each thread increments counter 100 times
            for (int i = 1; i <= 100; i++) {

                incrementCounter();

            }

        }
    }

    public static void main(String[] args) {

        // Creating three threads
        Thread thread1 = new Thread(new CounterTask());
        Thread thread2 = new Thread(new CounterTask());
        Thread thread3 = new Thread(new CounterTask());

        // Starting all three threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Waiting for all threads to finish
        try {

            thread1.join();
            thread2.join();
            thread3.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;

        }

        // Displaying the final counter value
        System.out.println("Final Counter Value: " + counter);

    }
}
