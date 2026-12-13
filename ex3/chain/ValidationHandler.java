package chain;

public class ValidationHandler extends BaseHandler  {
    @Override
    public boolean handle(String request) {
        System.out.println("Проверка запроса...");
        if (!"GET".equals(request)) {
            System.out.println("Ошибка валидации: разрешён только GET");
            return false;
        }
        return handleNext(request); // Передаём дальше
    }
}
