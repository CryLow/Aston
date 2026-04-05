package org.example.proxy;

public class DocumentServiceProxy implements  DocumentService{
    private final DocumentService realService;
    private final boolean hasAccess;

    public DocumentServiceProxy(DocumentService realService, boolean hasAccess) {
        this.realService = realService;
        this.hasAccess = hasAccess;
    }

    @Override
    public void openDocument(String documentName) {
        if(!hasAccess) {
            System.out.println("Доступ к документу запрещен");
            return;
        }
        System.out.println("Доступ к документу разрешен");
        realService.openDocument(documentName);
    }
}