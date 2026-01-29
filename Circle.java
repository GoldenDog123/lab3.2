import java.util.Scanner;

public class Circle {
    private double radius;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập bán kính: ");
        radius = sc.nextDouble();
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public boolean isBigCircle() {
        return getArea() > 100;
    }

    public static void main(String[] args) {
        Circle circle = new Circle();
        circle.input();
        System.out.println("Diện tích: " + circle.getArea());
        System.out.println("Chu vi: " + circle.getPerimeter());
        
        if (circle.isBigCircle()) {
            System.out.println("Hình tròn lớn");
        } else {
            System.out.println("Hình tròn nhỏ");
        }
    }
}
