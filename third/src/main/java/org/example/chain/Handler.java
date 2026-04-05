package org.example.chain;

public abstract class Handler {
    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public void handle(Request request) {
        if(check(request) && next != null) {
            next.handle(request);
        }
    }

    protected abstract boolean check(Request request);
}