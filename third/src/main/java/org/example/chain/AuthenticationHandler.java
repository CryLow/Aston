package org.example.chain;

public class AuthenticationHandler extends Handler {
    @Override
    protected boolean check(Request request) {
        if(!request.isAuthenticated()) {
            System.out.println("Пользователь " + request.getUsername() + " не авторизован");
            return false;
        }
        System.out.println("Проверка авторизации пройдена");
        return true;
    }
}