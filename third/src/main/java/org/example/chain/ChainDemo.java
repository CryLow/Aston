package org.example.chain;

public final class ChainDemo {

    private ChainDemo() {}

    public static void run() {
        System.out.println("Chain of Responsibility");

        Handler authHandler = new AuthenticationHandler();
        Handler validationHandler = new ValidationHandler();
        Handler roleHandler = new RoleCheckHandler();

        authHandler.setNext(validationHandler).setNext(roleHandler);

        Request request = new Request("Дмитрий", true, true, "ADMIN");
        authHandler.handle(request);

    }
}