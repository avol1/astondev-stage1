package proxy;

import java.util.Objects;

public class LogProxy implements Resource {

    private final Resource resource;

    public LogProxy(Resource resource) {
        this.resource = Objects.requireNonNull(resource, "resource не может быть пустым");
    }

    @Override
    public void callApi() {
        System.out.println("Логирование началось");
        resource.callApi();
        System.out.println("Логирование закончилось");
    }
}
