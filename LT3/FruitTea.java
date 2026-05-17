package Ss12Rikke;

import java.util.ArrayList;
import java.util.Scanner;

public class FruitTea extends Drink{
    public FruitTea(int id, String name, Double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lắc với đá và trái cây tươi");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Drink> danhsachN = new ArrayList<>();
        int chon;
        do {
            System.out.println("""
                    ===============MENU===============
                    1.Thêm món vào MENU
                    2.Hiển thị MENU
                    3.Áp dụng mã giảm giá
                    4.Xóa món
                    5.Thống kê
                    6.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Thêm sản phẩm: 1:Coffe | 2:FruitTea");
                    int loai = Integer.parseInt(sc.nextLine());

                    System.out.println("Nhập ID sản phẩm:");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập tên sản phẩm:");
                    String name = sc.nextLine();
                    System.out.println("Nhập giá sản phẩm:");
                    Double price = Double.parseDouble(sc.nextLine());

                    if(loai == 1) {
                        danhsachN.add(new Coffee(id,name,price));
                        System.out.println("Thêm Coffee thành công");
                    } else if (loai == 2) {
                        danhsachN.add(new FruitTea(id,name,price));
                        System.out.println("Thêm FruitTea thành công");
                    } else {
                        System.out.println("Lựa chọng không đúng!");
                    }
                    break;
                case 2:
                    if(danhsachN.isEmpty()) {
                    System.out.println("Danh sách trống!");
                    }else {
                    System.out.println("===========Hiển thị MENU=========");
                    for(Drink d : danhsachN) {
                        System.out.println("ID:"+d.getId()+"| Name:"+d.getName()+"| Price:"+d.getPrice()+"| Prepare:");
                        d.prepare();
                    }
                }
                    break;
                case 3:
                    if(danhsachN.isEmpty()){
                        System.out.println("Danh sách MENU trống");
                    } else {
                        System.out.println("Nhập phần trăm giảm giá (%): ");
                        Double precent = Double.parseDouble(sc.nextLine());
                        for(Drink d : danhsachN) {
                            d.applyDiscount(precent);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Nhập ID cần xóa:");
                    int xoa = Integer.parseInt(sc.nextLine());
                    boolean found = false;

                    for(Drink d : danhsachN) {
                        if(d.getId() == xoa) {
                            danhsachN.remove(d);
                            found = true;
                        }
                    }
                    if(!found) {
                        System.out.println("Không tìm thấy ID");
                    }
                    break;
                case 5:
                    if(danhsachN.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        int tongGia = 0;
                        for(Drink d : danhsachN) {
                            tongGia +=d.getPrice();
                        }
                        double tongTien = tongGia / danhsachN.size();
                        System.out.println("Tổng giá tiền trung bình của tất cả đồ uống: "+tongTien);
                    }
                    break;
                case 6:
                    System.out.println("Thoát");
                    break;
                default:
                    System.out.println("Vui lòng chọn đúng định dạng");
                    break;
            }
        }while (true);
    }
}
