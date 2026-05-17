package Ss12Rikke;

public class Lecturer extends Staff{
    private int teachingHours;

    public Lecturer(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    public Lecturer(int id, String name, Double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public int getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return getBaseSalary()+(teachingHours * 200000);
    }

    public void checkPerformance() {
        System.out.println("Kiểm tra giảng viên");
    }
}
