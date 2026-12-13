package decorator;

public class FileDataSource implements DataSource {

    private final String source;

    public FileDataSource(String source) {
        this.source = source;
    }

    @Override
    public void writeData(String data) {
        System.out.println("Записано в файл: " + this.source);
    }

    @Override
    public String readData() {
        return  "Загружено из файла: " + this.source;
    }
}
