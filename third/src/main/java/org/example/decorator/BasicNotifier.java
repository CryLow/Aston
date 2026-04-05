package org.example.decorator;

public class BasicNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Базовое уведомление: " + message);
    }
}