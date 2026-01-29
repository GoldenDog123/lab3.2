public class Car {
    private String brand;
    private String model;
    private int speed;

    public Car(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    public void accelerate(int value) {
        speed += value;
        System.out.println("Tăng tốc: +" + value);
    }

    public void brake(int value) {
        speed -= value;
        if (speed < 0) {
            speed = 0;
        }
        System.out.println("Giảm tốc: -" + value);
    }

    public void displayStatus() {
        System.out.println("Model: " + model + " - Speed: " + speed);
    }

    public boolean isOverSpeed() {
        return speed > 100;
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", "Camry", 50);
        car.displayStatus();
        
        car.accelerate(60);
        car.displayStatus();
        
        car.brake(20);
        car.displayStatus();
        
        if (car.isOverSpeed()) {
            System.out.println("Xe đang vượt quá tốc độ cho phép");
        }
    }
}
