package thred_tp1_ex1_os;

import java.util.Scanner;

public class Exercise2 {
    static int[] nbrs;
    static double average;
    static int max;
    static int min;
    static double variance;

    static class AverageTask implements Runnable {

        public void run() {

            double sum = 0;

            for (int i = 0; i < nbrs.length; i++) {
                sum = sum + nbrs[i];
            }

            average = sum / nbrs.length;
        }
    }

    // Thread 2: Find the maximum.
    static class MaximumTask implements Runnable {
        public void run() {

            max = nbrs[0];

            for (int i = 0; i < nbrs.length; i++) {
                if (nbrs[i] > max) {
                    max = nbrs[i];
                }
            }
        }
    }

    // Thread 3: Find the minimum.
    static class MinimumTask implements Runnable {

        @Override
        public void run() {

            min = nbrs[0];

            for (int i = 0; i < nbrs.length; i++) {
                if (nbrs[i] < min) {
                    min = nbrs[i];
                }
            }
        }
    }

    // Thread 4: Calculate the sample variance.
    static class VarianceTask implements Runnable {

        private final Thread averageThread;

        public VarianceTask(Thread averageThread) {
            this.averageThread = averageThread;
        }

        @Override
        public void run() {

            // Wait for the average to be calculated.
            try {
                averageThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            double sum = 0;

            for (int i = 0; i < nbrs.length; i++) {
                double difference = nbrs[i] - average;
                sum += difference * difference;
            }

            // Sample variance: divide by n - 1.
            variance = sum / (nbrs.length - 1);
        }
    }

    public static void main(String[] args) {

        int n;
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter the array size:");
        n = scanner.nextInt();

        if (n < 2) {
            System.out.println("Enter at least two numbers.");
            scanner.close();
            return;
        }

        nbrs = new int[n];

        for (int i = 0; i < nbrs.length; i++) {
            System.out.println(" enter nober " + (i + 1) + " : ");
            nbrs[i] = scanner.nextInt();
        }

        // Create the four worker threads.
        Thread averageThread =
            new Thread(new AverageTask(), "Average");

        Thread maximumThread =
            new Thread(new MaximumTask(), "Maximum");

        Thread minimumThread =
            new Thread(new MinimumTask(), "Minimum");

        Thread varianceThread =
            new Thread(new VarianceTask(averageThread), "Variance");

        // Start the four threads.
        averageThread.start();
        maximumThread.start();
        minimumThread.start();
        varianceThread.start();

        // Wait for the workers to finish.
        try {
            averageThread.join();
            maximumThread.join();
            minimumThread.join();
            varianceThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("The calculation was interrupted.");
            scanner.close();
            return;
        }

        // Display the results.
        System.out.printf("The average value is %.2f%n", average);
        System.out.println("The minimum value is " + min);
        System.out.println("The maximum value is " + max);
        System.out.printf("The variance value is %.5f%n", variance);

        scanner.close();
    }
}