package Taskw3;


class DigitalWallet {

    private int userId;
    private String username;
    private double walletBalance;

    
    DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;
        this.walletBalance = walletBalance;
    }

    
    void addMoney(double amount) {

        if (amount > 0) {
            walletBalance += amount;

            System.out.println("Money added successfully!");
            System.out.println("Added Amount: Rs." + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    
    void makePayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
        }
        else if (amount > walletBalance) {
            System.out.println("Insufficient wallet balance!");
        }
        else {
            walletBalance -= amount;

            System.out.println("Payment successful!");
            System.out.println("Paid Amount: Rs." + amount);
        }
    }

    
    void displayWallet() {

        System.out.println("\n----- WALLET DETAILS -----");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: Rs." + walletBalance);
    }
}

public class ECommerceWallet {

    public static void main(String[] args) {

        DigitalWallet w1 = new DigitalWallet(101, "Madhan", 1000);

        w1.displayWallet();

        
        w1.addMoney(500);

        
        w1.makePayment(300);

      
        w1.makePayment(2000);

        
        w1.addMoney(-100);

       
        w1.displayWallet();
    }
}

