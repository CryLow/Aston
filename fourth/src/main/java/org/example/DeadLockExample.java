package org.example;

public class DeadLockExample {

    private static final Object LOCK_1 = new Object();
    private static final Object LOCK_2 = new Object();

    public static void run() {
        System.out.println("Запуск DeadLock...");

        Thread t1 = new Thread(() -> {
            synchronized (LOCK_1) {
                System.out.println("Поток 1 захватил LOCK_1");
                sleep(100);

                System.out.println("Поток 1 пытается захватить LOCK_2");
                synchronized (LOCK_2) {
                    System.out.println("Поток 1 захватил LOCK_2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (LOCK_2) {
                System.out.println("Поток 2 захватил LOCK_2");
                sleep(100);

                System.out.println("Поток 2 пытается захватить LOCK_1");
                synchronized (LOCK_1) {
                    System.out.println("Поток 2 захватил LOCK_1");
                }
            }
        });

        t1.start();
        t2.start();
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}