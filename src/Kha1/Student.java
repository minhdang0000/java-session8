package Kha1;

public class Student {
    private int id;
    private String name;
    private int age;
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Student student1 = new Student(1,"Nguyen Van Buoi",18);
        Student student2 = new Student(2,"Nguyen Van Lon",20);
        System.out.println("ID: " + student1.id + ", Name: " + student1.name + ", Age: " + student1.age);
        System.out.println("ID: " + student2.id + ", Name: " + student2.name + ", Age: " + student2.age);
    }
}
