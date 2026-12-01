package HAbstract;


interface Payment {

    void pay(double amount);

    void refund(double amount);
}

class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunded ₹" + amount + " to Credit Card");
    }
}

public class InterfaceExample {

    public static void main(String[] args) {

        CreditCardPayment payment = new CreditCardPayment();

        payment.pay(5000);
        payment.refund(1000);
    }
}

