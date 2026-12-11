package nguyenthanhnhanGiT2;

public class BankAccount {


    protected String accountNumber;
    protected String ownerName;
    protected double balance;

    // Constructor khong tham so
    public BankAccount() {
        accountNumber = "";
        ownerName = "";
        balance = 0;
    }

    // Constructor co tham so
    public BankAccount(String accountNumber, String ownerName,
                       double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance >= 0 ? balance : 0;
    }

    // Nap tien
    public void deposit(double amount) {
        if (amount <= 0 || Double.isNaN(amount)
                || Double.isInfinite(amount)) {
            System.out.println("So tien nap khong hop le!");
            return;
        }

        balance += amount;
        System.out.println("Nap tien thanh cong: " + amount);
    }

    // Nap tien co ghi chu - Overloading
    public void deposit(double amount, String description) {
        if (amount <= 0 || Double.isNaN(amount)
                || Double.isInfinite(amount)) {
            System.out.println("So tien nap khong hop le!");
            return;
        }

        balance += amount;
        System.out.println("Nap tien: " + amount);
        System.out.println("Ghi chu: " + description);
    }

    // Rut tien
    public boolean withdraw(double amount) {
        if (amount <= 0 || Double.isNaN(amount)
                || Double.isInfinite(amount)) {
            System.out.println("So tien rut khong hop le!");
            return false;
        }

        if (amount > balance) {
            System.out.println("So du khong du!");
            return false;
        }

        balance -= amount;
        System.out.println("Rut tien thanh cong: " + amount);
        return true;
    }

    // Hien thi thong tin
    public void displayInfo() {
        System.out.println("So tai khoan: " + accountNumber);
        System.out.println("Chu tai khoan: " + ownerName);
        System.out.println("So du: " + balance);
    }
}

