package Kha2;

public class Book {
    private String title;
    private String author;
    private double price;
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {
        Book b1 = new Book("Dac Nhan Tam","Dale Carnegie",25);
        System.out.println("Title: " + b1.title +", Author: " +b1.author+ ", Price: "+b1.price);
    }
}
