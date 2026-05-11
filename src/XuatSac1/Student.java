package XuatSac1;

import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private double gpa;
    public static int countStudent;
    public final double SCORE_FACTOR = 0.25;
    Scanner sc = new Scanner(System.in);
    public Student() {
        countStudent++;
    }

    public Student(int id, String name, double gpa) {
        this();
        this.id = id;
        this.name = name;
        this.gpa = gpa;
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

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void input(){
        System.out.print("Nhập id sinh viên: ");
        id = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập tên sinh viên: ");
        name = sc.nextLine();
        System.out.print("Nhập gpa sinh viên: ");
        gpa = Double.parseDouble(sc.nextLine());
    }
    public void print(){
        System.out.println("ID sinh viên: " + id);
        System.out.println("Họ tên sinh viên: " + name);
        System.out.println("GPA sinh viên: " + gpa);
    }
    public static int getTotalStudent(){
        return countStudent;
    }
}
