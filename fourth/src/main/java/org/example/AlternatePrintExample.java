package org.example;

public class AlternatePrintExample {

    private static final Object LOCK = new Object();
    private static boolean oneTurn = true;

    public static void run() {
        Thread t1 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (!oneTurn) {
                        waitOnLock();
                    }
                    System.out.print("1 ");
                    oneTurn = false;
                    LOCK.notifyAll();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (oneTurn) {
                        waitOnLock();
                    }
                    System.out.print("2 ");
                    oneTurn = true;
                    LOCK.notifyAll();
                }
            }
        });

        t1.start();
        t2.start();
    }

    private static void waitOnLock() {
        try {
            LOCK.wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}