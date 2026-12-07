package Taskw3;

class MobileRecharge {

    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;
    private double balance;

    
    MobileRecharge(String mobileNumber, String operator) {
        setMobileNumber(mobileNumber);
        this.operator = operator;
        this.rechargeAmount = 0;
        this.validity = 0;
        this.balance = 0;
    }

    
    public void setMobileNumber(String mobileNumber) {
        if (mobileNumber.matches("[6-9][0-9]{9}")) {
            this.mobileNumber = mobileNumber;
        } else {
            System.out.println("Invalid mobile number!");
        }
    }

    
    public void recharge(double amount, int days) {

        if (mobileNumber == null) {
            System.out.println("Recharge failed! Invalid mobile number.");
        }
        else if (amount <= 0 || days <= 0) {
            System.out.println("Invalid recharge amount or validity!");
        }
        else {
            rechargeAmount = amount;
            validity = days;
            balance += amount;

            System.out.println("\nRecharge Successful!");
            System.out.println("Recharge Amount: Rs." + amount);
            System.out.println("Validity: " + days + " days");
        }
    }

    
    public void displayRecharge() {

        System.out.println("\n----- RECHARGE DETAILS -----");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Recharge Amount: Rs." + rechargeAmount);
        System.out.println("Validity: " + validity + " days");
        System.out.println("Recharge Balance: Rs." + balance);
    }
}

public class Main {

    public static void main(String[] args) {

        MobileRecharge m1 =
            new MobileRecharge("9876543210", "Jio");

        m1.recharge(299, 28);

        m1.displayRecharge();

        
        m1.recharge(-100, 28);
    }
}
