package nguyenthanhnhanGiT2;



public class CheckingAccount extends BankAccount {
    protected double transactionFee;

    // Constructor khong tham so
    public CheckingAccount() {
        super();
        transactionFee = 0;
    }

    // Constructor co tham so
    public CheckingAccount(String accountNumber, String ownerName,
                           double balance, double transactionFee) {
        super(accountNumber, ownerName, balance);
        this.transactionFee = transactionFee;
    }

    // Override phuong thuc withdraw()
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("So tien rut khong hop le!");
        } else if (amount + transactionFee > balance) {
            System.out.println("So du khong du de rut tien va tra phi!");
        } else {
            balance -= amount + transactionFee;
            System.out.println("Rut tien thanh cong: " + amount);
            System.out.println("Phi giao dich: " + transactionFee);
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Phi giao dich: " + transactionFee);
    }
}

