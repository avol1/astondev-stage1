package strategy;

import java.util.Objects;

public class DocumentPrinter {
    private Printable strategy;

    public DocumentPrinter(Printable strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Стратегия не может быть null");
    }

    public void setStrategy(Printable strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Стратегия не может быть null");
    }

    public void printDocument() {
        strategy.print();
    }
}
