package chain;

public class AuthHandler extends BaseHandler {
    @Override
    public boolean handle(String request) {
        System.out.println("Проверка авторизации...");
        return handleNext(request);
    }
}
