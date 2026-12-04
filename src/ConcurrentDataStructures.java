
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentDataStructures {

    // Shared thread-safe list
    static CopyOnWriteArrayList<String> sharedList =
            new CopyOnWriteArrayList<>();

    // Writer thread
    static class WriterThread implements Runnable {

        private String name;

        WriterThread(String name) {
            this.name = name;
        }

        @Override
        public void run() {

            for (int i = 1; i <= 5; i++) {

                String item = name + " - Item " + i;

                sharedList.add(item);

                System.out.println(
                    Thread.currentThread().getName()
                    + " added: " + item
                );
            }
        }
    }

    // Reader thread
    static class ReaderThread implements Runnable {

        @Override
        public void run() {

            for (int i = 1; i <= 5; i++) {

                System.out.println(
                    Thread.currentThread().getName()
                    + " reading list: " + sharedList
                );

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

        // Creating two writer threads
        Thread writer1 = new Thread(
                new WriterThread("Writer 1")
        );

        Thread writer2 = new Thread(
                new WriterThread("Writer 2")
        );

        // Creating one reader thread
        Thread reader1 = new Thread(
                new ReaderThread()
        );

        // Starting all threads
        writer1.start();
        writer2.start();
        reader1.start();

        // Waiting for all threads to finish
        try {

            writer1.join();
            writer2.join();
            reader1.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;

        }

        // Displaying final list
        System.out.println("\nFinal Shared List:");
        System.out.println(sharedList);

        System.out.println(
                "\nTotal Elements: " + sharedList.size()
        );
    }
}
