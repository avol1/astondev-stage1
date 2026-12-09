import chain.Service;
import strategy.*;
import java.util.List;

void main() {
//  Стратегия
    List<Printable> strategy = List.of(new Word(), new Excel(), new PDF());
    strategy.forEach(Printable::Print);
//  Цепочка обязанностей
    new Service(() -> System.out.println("Что-то делает"),
            new Service(() -> System.out.println("Еще что-то делает"),
                    new Service(() -> System.out.println("Последний раз что-то делает")))).execute();

}