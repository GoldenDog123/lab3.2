import java.util.Scanner;

public class Student {
    private String id;
    private String name;
    private double score;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        id = sc.nextLine();
        System.out.print("Nhập tên: ");
        name = sc.nextLine();
        System.out.print("Nhập điểm: ");
        score = sc.nextDouble();
    }

    public void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Score: " + score);
    }

    public boolean isPass() {
        return score >= 5;
    }

    public static void main(String[] args) {
        Student student = new Student();
        student.input();
        student.display();
        
        if (student.isPass()) {
            System.out.println("Sinh viên ĐẠT");
        } else {
            System.out.println("Sinh viên KHÔNG ĐẠT");
        }
    }
}
