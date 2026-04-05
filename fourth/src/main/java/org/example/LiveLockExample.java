package org.example;

public class LiveLockExample {

    static class Worker {
        private final String name;
        private boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public boolean isActive() {
            return active;
        }

        public void work(SharedResource resource, Worker otherWorker) {
            while (active) {
                if (resource.getOwner() != this) {
                    sleep(50);
                    continue;
                }

                if (otherWorker.isActive()) {
                    System.out.println(name + " уступает ресурс " + otherWorker.name);
                    resource.setOwner(otherWorker);
                    continue;
                }

                System.out.println(name + " работает с ресурсом");
                active = false;
                resource.setOwner(otherWorker);
            }
        }
    }

    static class SharedResource {
        private Worker owner;

        public SharedResource(Worker owner) {
            this.owner = owner;
        }

        public Worker getOwner() {
            return owner;
        }

        public void setOwner(Worker owner) {
            this.owner = owner;
        }
    }

    public static void run() {
        System.out.println("Запуск LiveLock...");

        Worker worker1 = new Worker("Поток 1");
        Worker worker2 = new Worker("Поток 2");

        SharedResource resource = new SharedResource(worker1);

        Thread t1 = new Thread(() -> worker1.work(resource, worker2));
        Thread t2 = new Thread(() -> worker2.work(resource, worker1));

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