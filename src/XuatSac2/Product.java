package XuatSac2;

import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;
    public static int AUTO_ID = 1;
    public final String WAREHOUSE_CODE = "KHO-01";
    Scanner sc = new Scanner(System.in);
    public Product() {
        this.id = AUTO_ID;
        AUTO_ID++;
    }

    public Product(int id, String name, double price) {
        this.id = AUTO_ID;
        AUTO_ID++;
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void input(){
        System.out.print("Nhập tên sản phẩm: ");
        name = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        price = Double.parseDouble(sc.nextLine());
    }
    public void print(){
        System.out.println("ID: " + id);
        System.out.println("Tên sản phẩm: " + name);
        System.out.println("Giá sản phẩm: " + price);
        System.out.println("Mã kho: "+WAREHOUSE_CODE);
    }
}
