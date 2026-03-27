package org.example.chain;

public class Request {
    private final String username;
    private final boolean authenticated;
    private final boolean valid;
    private final String role;

    public Request(String username, boolean authenticated, boolean valid, String role) {
        this.username = username;
        this.authenticated = authenticated;
        this.valid = valid;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public boolean isValid() {
        return valid;
    }

    public String getRole() {
        return role;
    }
}