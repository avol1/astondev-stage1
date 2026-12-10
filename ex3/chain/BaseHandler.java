package chain;

public abstract class BaseHandler implements Handler {
    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    protected boolean handleNext(String request) {
        if (next == null) {
            return true;
        }
        return next.handle(request);
    }
}
