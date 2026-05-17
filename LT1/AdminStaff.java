package Ss12Rikke;

import java.util.ArrayList;
import java.util.Scanner;

public class AdminStaff  extends Staff{
     private double bonus;

    public AdminStaff(double bonus) {
        this.bonus = bonus;
    }

    public AdminStaff(int id, String name, Double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return getBaseSalary()+bonus;
    }

    @Override
    public void checkPerformance() {
        System.out.println("Kiểm tra nhân viên");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Staff> danhsachNV = new ArrayList<>();
        int chon =0;
        while (chon!=5) {
            System.out.println("""
                   ============MENU============
                   1.Thêm mới
                   2.Hiển thị danh sách
                   3.Cập nhật
                   4.Xóa
                   5.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Chọn loại nhân sự 1.Giảng viên | 2.Nhân viên hành chính");
                    int loai = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập ID:");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập tên:");
                    String name = sc.nextLine();
                    System.out.println("Nhập lương cơ bản:");
                    Double baseSalary = Double.parseDouble(sc.nextLine());

                    if(loai == 1) {
                        System.out.println("Nhập số giờ dạy:");
                        int gioDay = Integer.parseInt(sc.nextLine());
                        danhsachNV.add(new Lecturer(id,name,baseSalary,gioDay));
                        System.out.println("Đã thêm giảng viên mới");
                    } else if (loai == 2) {
                        System.out.println("Nhập tiền thưởng:");
                        double bonus = Double.parseDouble(sc.nextLine());
                        danhsachNV.add(new AdminStaff(id,name,baseSalary,bonus));
                        System.out.println("Đã thêm nhân viên mới");
                    } else {
                        System.out.println("Không hợp lệ!");
                    }
                    break;
                case 2:
                    if(danhsachNV.isEmpty()) {
                        System.out.println("Danh sách trống");
                    } else {
                        System.out.println("\n====Danh sách nhân sự====");
                        for(Staff s : danhsachNV) {
                            System.out.println("Id:"+s.getId()+"|Tên:"+s.getName()+"|Tổng lương:"+s.calculateTotalSalary());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Nhập ID của nhân viên cần sửa:");
                    int idSua = Integer.parseInt(sc.nextLine());
                    boolean timThay = false;

                    for(Staff s : danhsachNV) {
                        if(s.getId() == idSua) {
                            System.out.println("Nhập tên mới:");
                            String tenMoi = sc.nextLine();
                            s.setName(tenMoi);
                            System.out.println("Cập nhật thành công!");
                            timThay = true;
                        }
                    }
                    break;
                case 4:
                    System.out.println("Nhập ID nhân viên cần xóa:");
                    int idXoa = Integer.parseInt(sc.nextLine());
                    boolean timXoa = false;

                    for(Staff s : danhsachNV) {
                        if(s.getId() == idXoa) {
                            danhsachNV.remove(s);
                            System.out.println("Xóa thành công!");
                            timXoa = true;
                        }
                    }
                    if(!timXoa) {
                        System.out.println("Không tìm thấy ID");
                    }
                    break;
                case 5:
                    System.out.println("Thoát!");
                    break;
                default:
                    System.out.println("Vui lòng nhập đúng định dạng từ 1->5");
                    break;
            }
        }
    }
}
