package decorator;

public class CacheDecorator extends DataSourceDecorator {
    private String cachedData;

    public CacheDecorator(DataSource wrapped) {
        super(wrapped);
    }

    @Override
    public void writeData(String data) {
        super.writeData(data);
        this.cachedData = null;
    }

    @Override
    public String readData() {
        String result = this.cachedData;

        if (result == null) {
            result = super.readData();
            this.cachedData = result;
        }

        return result;
    }
}
