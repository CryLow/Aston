package org.example.chain;

public class ValidationHandler extends Handler{
    @Override
    protected boolean check(Request request) {
        if(!request.isValid()) {
            System.out.println("Данные запроса не валидны");
            return false;
        }
        System.out.println("Проверка валидности пройдена");
        return true;
    }
}