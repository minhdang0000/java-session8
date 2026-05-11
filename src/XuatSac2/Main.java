package XuatSac2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sản phẩm: ");
        int n = Integer.parseInt(sc.nextLine());
        Product[] products = new Product[n];
        int choice;
        do {
            System.out.println("===== MENU SẢN PHẨM =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. In danh sách sản phẩm");
            System.out.println("3. Tìm sản phẩm theo khoảng giá");
            System.out.println("4. Thống kê số sản phẩm đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice =  Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:{
                    for (int i = 0; i < n; i++) {
                        products[i] = new Product();
                        System.out.println("Nhập thông tin sản phẩm thứ "+(i+1));
                        products[i].input();
                    }
                    break;
                }
                case 2:{
                    if (products[0] == null) {
                        System.out.println("Danh sách đang trống! Vui lòng chọn số 1 để nhập.");
                    }else {
                        for (int i = 0; i < n; i++) {
                            System.out.println("Sản phẩm thứ " + (i + 1) + " :");
                            products[i].print();
                        }
                    }
                    break;
                }
                case 3:{
                    if (products[0] == null) {
                        System.out.println("Danh sách đang trống! Vui lòng chọn số 1 để nhập.");
                    }else{
                        System.out.print("Nhập giá tối thiểu: ");
                        double min = Double.parseDouble(sc.nextLine());
                        System.out.print("Nhập giá tối đa: ");
                        double max = Double.parseDouble(sc.nextLine());
                        int dem = 0;
                        for (int i = 0; i < n; i++) {
                            if(products[i].getPrice() >= min && products[i].getPrice() <= max) {
                                products[i].print();
                                dem++;
                            }
                        }
                        if (dem == 0) {
                            System.out.println("Không tìm thấy sản phẩm nào trong khoảng giá này.");
                        }
                    }
                    break;
                }
                case 4:{
                    int soLuongHienTai = 0;
                    for (int i = 0; i < n; i++) {
                        if (products[i] != null) {
                            soLuongHienTai++;
                        }
                    }
                    System.out.println("Số lượng sản phẩm đang có trong danh sách: " + soLuongHienTai);
                    System.out.println("Tổng số sản phẩm (ID) đã được tạo ra trên hệ thống: " + (Product.AUTO_ID - 1));
                    break;
                }
                case 0:{
                    System.out.println("Thoát");
                    break;
                }
                default:{
                    System.out.println("Chọn sai,vui lòng chọn lại");
                    break;
                }
            }
        }while (choice != 0);
    }
}
