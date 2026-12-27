import java.util.Scanner;
class BankAccount {
    private int accountNumber;
    private String name;
    private double balance;
    BankAccount(int number, String n, double b) {
        accountNumber = number;
        name = n;
        balance = b;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }
    void withdraw(double amount) {
        if (amount > balance)
            System.out.println("Insufficient Balance");
        else if (amount > 0) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        }
    }
    double getBalance() {
        return balance;
    }
    void displayDetails() {
        System.out.println("Account Holder: " + name);
    }
}
class BankAccountSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double balance = sc.nextDouble();
        double deposit = sc.nextDouble();
        double withdraw = sc.nextDouble();
        BankAccount b = new BankAccount(number, name, balance);
        b.displayDetails();
        b.deposit(deposit);
        b.withdraw(withdraw);
        System.out.println("Final Balance: " + (int)b.getBalance());
    }
}
