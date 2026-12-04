
public class MultithreadingDemo {

    // Thread 1: Prints numbers from 1 to 10
    static class NumberPrinter implements Runnable {

        @Override
        public void run() {

            for (int i = 1; i <= 10; i++) {

                System.out.println("Number: " + i);

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    // Thread 2: Prints squares of numbers from 1 to 10
    static class SquarePrinter implements Runnable {

        @Override
        public void run() {

            for (int i = 1; i <= 10; i++) {

                System.out.println("Square of " + i + ": " + (i * i));

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Creating Runnable objects
        NumberPrinter numberTask = new NumberPrinter();
        SquarePrinter squareTask = new SquarePrinter();

        // Creating two threads
        Thread thread1 = new Thread(numberTask);
        Thread thread2 = new Thread(squareTask);

        // Starting both threads
        thread1.start();
        thread2.start();
    }
}
