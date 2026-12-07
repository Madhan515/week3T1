package Taskw3;


import java.util.Scanner;

interface PaymentGateway {

    void makePayment();

    void refundPayment();
}
class UPI implements PaymentGateway {

    String upiId;
    double amount;

    UPI(String upiId, double amount) {
        this.upiId = upiId;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("UPI Payment Successful!");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs." + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("UPI Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}
class CreditCard implements PaymentGateway {

    String cardNumber;
    double amount;

    CreditCard(String cardNumber, double amount) {
        this.cardNumber = cardNumber;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("Credit Card Payment Successful!");
        System.out.println("Card Number: XXXX-XXXX-XXXX-" +
                cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Amount: Rs." + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("Credit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}
class DebitCard implements PaymentGateway {

    String cardNumber;
    double amount;

    DebitCard(String cardNumber, double amount) {
        this.cardNumber = cardNumber;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("Debit Card Payment Successful!");
        System.out.println("Card Number: XXXX-XXXX-XXXX-" +
                cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Amount: Rs." + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("Debit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}
public class OnlineShoppingPaymentsGateway {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PaymentGateway payment;

        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Debit Card");

        System.out.print("Enter Payment Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Payment Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upi = sc.nextLine();

                payment = new UPI(upi, amount);
                break;

            case 2:
                System.out.print("Enter Credit Card Number: ");
                String credit = sc.nextLine();

                if (!credit.matches("\\d{16}")) {
                    System.out.println("Invalid Card Number!");
                    sc.close();
                    return;
                }

                payment = new CreditCard(credit, amount);
                break;

            case 3:
                System.out.print("Enter Debit Card Number: ");
                String debit = sc.nextLine();

                if (!debit.matches("\\d{16}")) {
                    System.out.println("Invalid Card Number!");
                    sc.close();
                    return;
                }

                payment = new DebitCard(debit, amount);
                break;

            default:
                System.out.println("Invalid Payment Choice!");
                sc.close();
                return;
        }

        System.out.println("\n1. Make Payment");
        System.out.println("2. Refund Payment");

        System.out.print("Enter Transaction Choice: ");
        int transaction = sc.nextInt();

        if (transaction == 1) {
            payment.makePayment();
        } else if (transaction == 2) {
            payment.refundPayment();
        } else {
            System.out.println("Invalid Transaction Choice!");
        }

        sc.close();
    }
}
