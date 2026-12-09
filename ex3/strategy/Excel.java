package strategy;

public class Excel implements Printable{
    @Override
    public void Print() {
        System.out.println("Вывод в формате Excel");
    }
}
