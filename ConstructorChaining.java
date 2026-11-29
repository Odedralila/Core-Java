class Account {
    Account() {
        System.out.println("Account constructor called");
    }
}

class SavingAccount extends Account {
    SavingAccount() {
        super();
        System.out.println("SavingAccount constructor called");
    }
}

class CurrentAccount extends Account {
    CurrentAccount() {
        super();
        System.out.println("CurrentAccount constructor called");
    }
}

public class ConstructorChaining {
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount();
        CurrentAccount c = new CurrentAccount();
    }
}