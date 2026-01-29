import java.util.Scanner;

public class Rectangle {
    private double length;
    private double width;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        length = sc.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        width = sc.nextDouble();
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public void display() {
        System.out.println("Length: " + length + " - Width: " + width);
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.input();
        rectangle.display();
        System.out.println("Diện tích: " + rectangle.getArea());
        System.out.println("Chu vi: " + rectangle.getPerimeter());
    }
}
