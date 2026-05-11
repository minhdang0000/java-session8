package XuatSac1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());
        Student[] students = new Student[n];
        int choice;
        do {
            System.out.println("===== MENU SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. In danh sách sinh viên");
            System.out.println("3. Tìm sinh viên GPA cao nhất");
            System.out.println("4. In tổng số sinh viên đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:{
                    for (int i = 0; i < n; i++) {
                        students[i] = new Student();
                        System.out.println("Nhập thông tin sinh viên thứ "+(i+1));
                        students[i].input();
                    }
                    break;
                }
                case 2:{
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên thứ "+(i+1)+ " :");
                        students[i].print();
                    }
                    break;
                }
                case 3:{
                    Student maxGPAStudent = students[0];
                    for (int i = 1; i < n; i++) {
                        if (maxGPAStudent.getGpa() < students[i].getGpa()) {
                            maxGPAStudent = students[i];
                        }
                    }
                    System.out.println("Sinh viên có GPA cao nhất: ");
                    maxGPAStudent.print();
                    break;
                }
                case 4:{
                    System.out.println("Tổng số sinh viên đã tạo là: " + Student.getTotalStudent());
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
        }while(choice != 0);
    }
}
