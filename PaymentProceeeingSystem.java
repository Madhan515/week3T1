package Taskw3;

import java.util.Scanner;

class Payment {

    void processPayment() {
        System.out.println("Processing Payment...");
    }
}
class UPIPayment extends Payment {

    String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment Successful!");
        System.out.println("UPI ID: " + upiId);
    }
}
class CardPayment extends Payment {

    String cardNumber;

    CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Card Payment Successful!");
        System.out.println("Card Number: XXXX-XXXX-XXXX-" 
                           + cardNumber.substring(cardNumber.length() - 4));
    }
}
class NetBankingPayment extends Payment {

    String bankName;

    NetBankingPayment(String bankName) {
        this.bankName = bankName;
    }

    @Override
    void processPayment() {
        System.out.println("Net Banking Payment Successful!");
        System.out.println("Bank Name: " + bankName);
    }
}
public class PaymentProceeeingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Enter Payment Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        Payment payment;

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upi = sc.nextLine();

                payment = new UPIPayment(upi);
                payment.processPayment();
                break;

            case 2:
                System.out.print("Enter Card Number: ");
                String card = sc.nextLine();

                if (!card.matches("\\d{16}")) {
                    System.out.println("Invalid Card Number!");
                    break;
                }

                payment = new CardPayment(card);
                payment.processPayment();
                break;

            case 3:
                System.out.print("Enter Bank Name: ");
                String bank = sc.nextLine();

                payment = new NetBankingPayment(bank);
                payment.processPayment();
                break;

            default:
                System.out.println("Invalid Payment Choice!");
        }

        sc.close();
    }
}
