import java.util.Scanner;

public class Employee {
    private String id;
    private String name;
    private double salary;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        id = sc.nextLine();
        System.out.print("Nhập tên: ");
        name = sc.nextLine();
        System.out.print("Nhập lương: ");
        salary = sc.nextDouble();
    }

    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Salary: " + salary);
    }

    public double calculateTax() {
        if (salary > 10000000) {
            return salary * 0.1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.input();
        employee.display();
        
        double tax = employee.calculateTax();
        if (tax == 0) {
            System.out.println("Không phải đóng thuế");
        } else {
            System.out.println("Số tiền thuế phải đóng: " + tax);
        }
    }
}
