import java.util.Scanner;

public class Payment {

    public static boolean processPayment(double amount) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Total amount: ₹" + amount);
        System.out.println("Choose payment method: 1. Card  2. UPI");
        int choice = sc.nextInt();

        System.out.println("Processing payment...");
        System.out.println("Payment Successful!");
        return true;
    }
}