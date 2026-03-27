package org.example.proxy;

public final class ProxyDemo {

    private ProxyDemo() {}

    public static void run() {
        System.out.println("Proxy");

        DocumentService service = new RealDocumentService();
        DocumentService proxy = new DocumentServiceProxy(service, true);
        proxy.openDocument("document.docs");

        DocumentService deniedProxy = new DocumentServiceProxy(service, false);
        deniedProxy.openDocument("secret_document.docs");
    }
}