package Ss12Rikke;

interface IPromotion {
     void applyDiscount(double percentage);
}
public abstract class Drink {
    private int id;
    private String name;
    private Double price;

    public Drink(int id, String name, Double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
    public void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            this.price = this.price - (this.price * (percentage / 100));
        }
    }
    public abstract void prepare();


}
