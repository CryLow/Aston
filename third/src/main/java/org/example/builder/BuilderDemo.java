package org.example.builder;

public final class BuilderDemo {

    private BuilderDemo() {}

    public static void run() {
        System.out.println("Builder");

        Computer computer = new Computer.Builder()
                .cpu("r5 5600x")
                .ram(32)
                .ssd(1000)
                .gpu("NVIDIA RTX 4060TI")
                .build();

        System.out.println(computer);
    }
}