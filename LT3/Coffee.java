package Ss12Rikke;

public class Coffee extends Drink{
    public Coffee(int id, String name, Double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bằng máy");
    }
}
