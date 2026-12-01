package GPolymorphismCompileTIme;
class Bank {

    void getInterestRate() {
        System.out.println("General bank interest rate: 5%");
    }
}

class SBI extends Bank {

    @Override
    void getInterestRate() {
        System.out.println("SBI interest rate: 6.5%");
    }
}

class HDFC extends Bank {

    @Override
    void getInterestRate() {
        System.out.println("HDFC interest rate: 7%");
    }
}


public class RunTIme_MethodOverRide {
	public static void main(String[] args) {

        Bank bank1 = new SBI();
        Bank bank2 = new HDFC();

        bank1.getInterestRate();
        bank2.getInterestRate();
    }

}
