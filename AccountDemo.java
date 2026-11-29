abstract class Account {
    int accountNo;
    double balance;

    Account(int no, double amount) {
        accountNo = no;
        balance = amount;
    }

    void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class Savings extends Account {
    double interestRate = 5.0;

    Savings(int no, double amount) {
        super(no, amount);
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) balance -= amount;
        else System.out.println("Insufficient balance");
    }
}

class Current extends Account {
    double overdraftLimit = 1000;

    Current(int no, double amount) {
        super(no, amount);
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) balance -= amount;
        else System.out.println("Overdraft limit exceeded");
    }
}

public class AccountDemo {
    public static void main(String[] args) {
        Savings s = new Savings(101, 5000);
        s.deposit(1000);
        s.withdraw(500);
        s.checkBalance();

        Current c = new Current(102, 3000);
        c.withdraw(3500);
        c.checkBalance();
    }
}