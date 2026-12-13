package strategy;

public class Excel implements Printable {
    @Override
    public void print() {
        System.out.println("Вывод в формате Excel");
    }
}
