public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Đã nạp: " + amount);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Đã rút: " + amount);
        } else {
            System.out.println("Số dư không đủ để rút");
        }
    }

    public double checkBalance() {
        return balance;
    }

    public void display() {
        System.out.println("STK: " + accountNumber + " - Chủ tài khoản: " + ownerName + " - Số dư: " + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", "Nguyen Van A", 5000000);
        account.display();
        
        account.deposit(2000000);
        System.out.println("Số dư hiện tại: " + account.checkBalance());
        
        account.withdraw(1000000);
        System.out.println("Số dư hiện tại: " + account.checkBalance());
    }
}
