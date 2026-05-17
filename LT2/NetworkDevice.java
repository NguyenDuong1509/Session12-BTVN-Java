package Ss12Rikke;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class NetworkDevice extends Asset{
    private int numberOfPorts;

    public int getNumberOfPorts() {
        return numberOfPorts;
    }

    public void setNumberOfPorts(int numberOfPorts) {
        this.numberOfPorts = numberOfPorts;
    }

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts){
        super(assetCode,name,purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return getPurchasePrice()*0.9;
    }

    @Override
    public String toString() {
        return super.toString()+("NumberOfPorts" + numberOfPorts);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Asset> danhsachTS = new ArrayList<>();
        int chon;
        do {
            System.out.println("""
                    ================MENU=============
                    1.Nhập tài sản
                    2.Xuất báo cáo
                    3.Tìm kiếm
                    4.Sửa giá mua
                    5.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Nhập tài sản| 1:Máy tính | 2:Thiết bị mạng");
                    int loai = Integer.parseInt(sc.nextLine());

                    System.out.println("Nhâp assetCode:");
                    String assetCode = sc.nextLine();
                    System.out.println("Nhập name:");
                    String name = sc.nextLine();
                    System.out.println("Nhập purchasePrice:");
                    Double purchasePrice = Double.parseDouble(sc.nextLine());
                    if(loai == 1) {
                        System.out.println("Nhập RAM:");
                        int ram = Integer.parseInt(sc.nextLine());
                        System.out.println("Nhập CPU:");
                        String cpu = sc.nextLine();
                        danhsachTS.add(new Computer(assetCode,name,purchasePrice,ram,cpu));
                        System.out.println("Thêm Máy tính thành công");
                    } else if (loai == 2) {
                        System.out.println("Nhập numberOfPorts:");
                        int numberOfPorts = Integer.parseInt(sc.nextLine());
                        danhsachTS.add(new NetworkDevice(assetCode,name,purchasePrice,numberOfPorts));
                        System.out.println("Thêm thiết bị mạng thành công");
                    } else {
                        System.out.println("Không hợp lệ");
                    }
                    break;
                case 2:
                    if(danhsachTS.isEmpty()){
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("==============Danh sách thiết bị============");
                        for(Asset ast : danhsachTS){
                            System.out.println("| AssetCode:"+ast.getAssetCode()+"| Name:"+ast.getName()+"| PurchasePrice:"+ast.getPurchasePrice()+"| MarketValue:"+ast.getMarketValue());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Vui lòng chọn loại tìm kiếm: |1.Tìm kiếm theo assetCode |2.Tìm kiếm theo purchasePrice");
                    int timKiem = Integer.parseInt(sc.nextLine());
                    if(timKiem == 1) {
                        System.out.println("Nhập assetCode:");
                        String ma = sc.nextLine();
                        timKiem(danhsachTS,ma);
                    } else if (timKiem == 2) {
                        System.out.println("Nhập purchasePrice:");
                        Double gia = Double.parseDouble(sc.nextLine());
                        timKiem(danhsachTS,gia);
                    } else {
                        System.out.println("Không hợp lệ!");
                    }
                    break;
                case 4:
                    System.out.println("Nhập assetCode cần sửa:");
                    String maSua = sc.nextLine();

                    boolean found = false;
                    for (Asset ast : danhsachTS) {
                        if(ast.getAssetCode().equalsIgnoreCase(maSua)) {
                            System.out.println("Thông tin cũ");
                            System.out.println(ast);

                            System.out.println("Nhập purchasePrice mới:");
                            Double giaMoi = Double.parseDouble(sc.nextLine());
                            ast.setPurchasePrice(giaMoi);

                            System.out.println("Cập nhật thành công!");
                            System.out.println("Thông tin mới!");
                            System.out.println(ast);

                            found = true;
                        }
                    }
                    if(!found){
                        System.out.println("Không tìm thấy assetCode!");
                    }
                    break;
                case 5:
                    System.out.println("Thoát!");
                    break;
                default:
                    System.out.println("Vui lòng chọn đúng định dạng");
                    break;
            }
        } while(true);
    }
    public static void timKiem(ArrayList<Asset> danhsachTS,String ma) {
            boolean found = false;
            for(Asset ast : danhsachTS) {
                if(ast.getAssetCode().equalsIgnoreCase(ma)) {
                    System.out.println(ast);
                    found = true;
                }
            }
        if(!found) {
            System.out.println("Không tìm thấy!");
        }
    }
    public static void timKiem(ArrayList<Asset> danhsachTS,double gia) {
        boolean found = false;
        for(Asset ast : danhsachTS) {
            if(ast.getPurchasePrice() > gia) {
                System.out.println(ast);
                found = true;
            }
        }
        if(!found) {
            System.out.println("Không tìm thấy!");
        }
    }
}
