package org.example.chain;

public class RoleCheckHandler extends Handler{
    @Override
    protected boolean check(Request request) {
        if(!"ADMIN".equals(request.getRole())) {
            System.out.println("Недостаточно прав доступа");
            return false;
        }
        System.out.println("Добро пожаловать, " + request.getUsername() + "!");
        return true;
    }
}