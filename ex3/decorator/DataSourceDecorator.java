package decorator;

import java.util.Objects;

public abstract class DataSourceDecorator implements DataSource {
    private final DataSource wrapped;

    public DataSourceDecorator(DataSource wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped, "wrapped не может быть пустым");
    }
    @Override
    public void writeData(String data) {
        wrapped.writeData(data);
    }

    @Override
    public String readData() {
        return wrapped.readData();
    }
}
