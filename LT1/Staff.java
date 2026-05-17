package Ss12Rikke;

interface ICapability {
     void checkPerformance();
}
abstract class Staff implements ICapability {
    private int id;
    private String name;
    private Double baseSalary;

    public Staff() {
    }

    public Staff(int id, String name, Double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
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

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public abstract double calculateTotalSalary();

}
