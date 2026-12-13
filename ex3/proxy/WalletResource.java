package proxy;

public class WalletResource implements Resource {
    @Override
    public void callApi() {
        System.out.println("Вызов сервиса");
    }
}
