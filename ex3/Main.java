import adapter.*;
import builder.*;
import chain.Service;
import decorator.CacheDecorator;
import decorator.DataSourceDecorator;
import decorator.FileDataSource;
import proxy.LogProxy;
import proxy.WalletResource;
import strategy.*;
import java.util.List;

void main() {
    // Стратегия
    List<Printable> strategy = List.of(new Word(), new Excel(), new PDF());
    strategy.forEach(Printable::Print);

    // Цепочка обязанностей
    new Service(() -> System.out.println("Что-то делает"),
            new Service(() -> System.out.println("Еще что-то делает"),
                    new Service(() -> System.out.println("Последний раз что-то делает")))).execute();

    // Билдер
    Mail mail = new Mail.MailBuilder("me@mail.ru", List.of("user1@mail.ru", "user2@mail.ru"))
            .setSubject("Привет")
            .setBody("Текст письма")
            .build();

    // Прокси
    new LogProxy(new WalletResource()).callApi();

    // Декоратор
    DataSourceDecorator decorator = new CacheDecorator(new FileDataSource("text.txt"));
    decorator.writeData("test");
    System.out.println(decorator.readData());

    // Адаптер
    SOAPService soap = new CalculateService();
    JsonDataProvider adapter = new XmlToJsonAdapter(soap);

    Notifier notifier = new Notifier();
    notifier.notify(adapter.getJsonData());

}