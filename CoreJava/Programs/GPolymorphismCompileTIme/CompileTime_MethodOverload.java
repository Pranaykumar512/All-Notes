package GPolymorphismCompileTIme;

class Payment {

    // Pay using cash
    void pay(int amount) {
        System.out.println("Paid ₹" + amount + " using Cash");
    }

    // Pay using card
    void pay(int amount, String cardNumber) {
        System.out.println("Paid ₹" + amount + " using Card");
        System.out.println("Card Number: " + cardNumber);
    }

    // Pay using UPI
    void pay(int amount, String upiId, String bankName) {
        System.out.println("Paid ₹" + amount + " using UPI");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Bank: " + bankName);
    }

    // Pay using card with EMI
    void pay(double amount, int months) {
        System.out.println("Paid ₹" + amount + " using EMI");
        System.out.println("EMI Duration: " + months + " months");
    }
}





public class CompileTime_MethodOverload {
	public static void main(String[] args) {
		Payment payment = new Payment();

        payment.pay(500);

        System.out.println();

        payment.pay(2000, "1234-5678-9012");

        System.out.println();

        payment.pay(3000, "pranay@upi", "SBI");

        System.out.println();

        payment.pay(15000.50, 6);
		
	}

}
