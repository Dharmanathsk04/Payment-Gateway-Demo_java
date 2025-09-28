
import java.util.Scanner;

interface payment {

    void pay(double amount);
}

class CreditCardpaymnet implements payment {

    public void pay(double amount) {

        System.out.println("paid " +amount+" using credit card.");
    }
}

class Paypalpayment implements payment {

    public void  pay(double amount) {

        System.out.println("paid " +amount+" using paypal.");
    }
}

class Upipayment implements payment {

    public void pay(double amount) {


        System.out.println("paid " + amount+" using upi");
    }
}


public class paymentGateway {
    
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("---payment gateway---");

    System.out.print("enter amount to pay : ");

    double amount = sc.nextDouble();

    System.out.println("chose payment method: 1.Credit card  2.paypal  3.UPI");

    int choice = sc.nextInt();

    payment payment = null;

    switch (choice) {

        case 1:
        payment = new CreditCardpaymnet();
        break;

        case 2:
        payment = new Paypalpayment();
        break;

        case 3:
        payment = new Upipayment();
        break;

        default:
        System.out.println("invalid choice!");
        System.exit(0);


    }

    payment.pay(amount);

    sc.close();

}

}
