import java.util.Scanner;

public class Book {
    private String title;
    private String author;
    private double price;
    private int year;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên sách: ");
        title = sc.nextLine();
        System.out.print("Nhập tác giả: ");
        author = sc.nextLine();
        System.out.print("Nhập giá: ");
        price = sc.nextDouble();
        System.out.print("Nhập năm xuất bản: ");
        year = sc.nextInt();
    }

    public void display() {
        System.out.println("Title: " + title + " - Author: " + author + " - Price: " + price + " - Year: " + year);
    }

    public boolean isExpensive() {
        return price > 200000;
    }

    public boolean isOldBook() {
        return year < 2015;
    }

    public static void main(String[] args) {
        Book book = new Book();
        book.input();
        book.display();
        
        if (book.isExpensive()) {
            System.out.println("Sách có giá cao");
        }
        
        if (book.isOldBook()) {
            System.out.println("Sách xuất bản trước năm 2015");
        }
    }
}
