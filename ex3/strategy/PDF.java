package strategy;

public class PDF implements Printable {
    @Override
    public void print() {
        System.out.println("Вывод в формате PDF");
    }
}
