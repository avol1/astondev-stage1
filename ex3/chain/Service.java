package chain;

import java.util.Objects;

public class Service {
    private final Runnable action;
    private final Service nextService;

    public Service(Runnable action, Service nextService) {
        this.action = Objects.requireNonNull(action, "action не может быть null");
        this.nextService = nextService;
    }

    public Service(Runnable action) {
        this(action, null);
    }

    public void execute() {
        action.run();

        if (nextService != null) {
            nextService.execute();
        }
    }
}
