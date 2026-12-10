package adapter;

public class CalculateService implements SOAPService {
    @Override
    public String receive() {
        return "Возвращает XML";
    }
}
