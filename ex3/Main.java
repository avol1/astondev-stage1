import adapter.*;
import builder.*;
import chain.*;
import decorator.*;
import proxy.*;
import strategy.*;
import java.util.List;

void main() {
    // Стратегия
    DocumentPrinter printer = new DocumentPrinter(new Word());
    printer.printDocument();

    printer.setStrategy(new Excel());
    printer.printDocument();

    printer.setStrategy(new PDF());
    printer.printDocument();

    // Цепочка обязанностей
    Handler chain = new ValidationHandler();
    chain.setNext(new AuthHandler());
    chain.handle("POST");

    // Билдер
    Mail mail = new Mail.MailBuilder("me@mail.ru", List.of("user1@mail.ru", "user2@mail.ru"))
            .setSubject("Привет")
            .setBody("Текст письма")
            .build();

    // Прокси
    new LogWalletProxy().callApi();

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