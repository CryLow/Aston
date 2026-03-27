package org.example.proxy;

public class RealDocumentService implements DocumentService {
    @Override
    public void openDocument(String documentName) {
        System.out.println("Открытие документа: " + documentName);
    }
}