package Taskw3;

class Account {

    int accountNumber;
    String holderName;
    double balance;

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }
}
class SavingsAccount extends Account {

    SavingsAccount(int number, String name, double balance) {
        super(number, name, balance);
    }

    double calculateInterest() {
        return balance * 0.04;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- SAVINGS ACCOUNT -----");
        super.displayDetails();
        System.out.println("Interest Rate: 4%");
        System.out.println("Interest: Rs." + calculateInterest());
    }
}
class CurrentAccount extends Account {

    CurrentAccount(int number, String name, double balance) {
        super(number, name, balance);
    }

    double calculateServiceCharge() {
        return balance * 0.02;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- CURRENT ACCOUNT -----");
        super.displayDetails();
        System.out.println("Service Charge Rate: 2%");
        System.out.println("Service Charge: Rs." + calculateServiceCharge());
    }
}
class FixedDepositAccount extends Account {

    int duration;

    FixedDepositAccount(int number, String name,
                        double balance, int duration) {
        super(number, name, balance);
        this.duration = duration;
    }

    double calculateInterest() {
        return balance * 0.07 * duration;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- FIXED DEPOSIT ACCOUNT -----");
        super.displayDetails();
        System.out.println("Duration: " + duration + " Years");
        System.out.println("Interest Rate: 7%");
        System.out.println("Interest: Rs." + calculateInterest());
        System.out.println("Maturity Amount: Rs." +
                           (balance + calculateInterest()));
    }
}

public class BankAccountType {
        public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(101, "Madhan", 50000);

        CurrentAccount c1 = new CurrentAccount(102, "Kumar", 80000);

        FixedDepositAccount f1 = new FixedDepositAccount(103, "Ravi", 100000, 2);

        s1.displayDetails();

        c1.displayDetails();

        f1.displayDetails();
    }
}
 