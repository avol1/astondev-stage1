package strategy;

public class PDF implements Printable {
    @Override
    public void Print() {
        System.out.println("Вывод в формате PDF");
    }
}
