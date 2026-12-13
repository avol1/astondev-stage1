package proxy;

public class LogWalletProxy implements Resource {

    private Resource resource;

    @Override
    public void callApi() {
        System.out.println("Логирование началось");
        if (this.resource == null) {
            this.resource = new WalletResource(); // Создаём только при первом вызове
        }
        this.resource.callApi();
        System.out.println("Логирование закончилось");
    }
}
