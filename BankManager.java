package Taskw3;

class BankAccount{
    int accountNumber;
    String accountHolderName;
    double balance;

    public BankAccount(int accountNumber,String accountHoldeString,double balance){
        this. accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

void deposit(double amount){

    if(amount > 0){
        amount += balance;
        System.out.println("Deposit:" + amount);
    }else{
        System.out.println("Invalid deposit!!");
    }
}

void withdraw(double amount){

    if(amount <= 0){
        System.out.println("Invalid withdraw amount!!");
    }else if(balance <= amount){
        System.out.println("Withdraw:" + amount);
    }else{
        System.out.println("Inavalid withdraw!!");
    }
}

void displayBalance(){

   
        System.out.println("Account number:" + accountNumber);
        System.out.println("Account Holder Name:" + accountHolderName);
        System.out.println("Balance : " + balance);
    
}
}
public class BankManager {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(1324567890,"Kishore",13000);
        BankAccount b2 = new BankAccount(1234567890,"Madhan", 12000);
        
        b1.deposit(2000);
        b1.withdraw(1000);
        b1.displayBalance();



        b2.deposit(2000);
        b2.withdraw(1000);
        b2.displayBalance();
    }
}
