package FInheritance;
class Bank{
	String nameString;
	public Bank(String nameString) {
		this.nameString=nameString;
	}
	public void BankDetails() {
		System.out.println("bank name is "+nameString);
	}
}

class Loan extends Bank{
	int amount;
	public Loan(int amout,String namString) {
		super(namString);
		this.amount=amout;
	}
	public void loanDetails() {
		System.out.println("bank name is "+nameString+" and loan amount is "+amount);
		
	}
}

class Account extends Bank{
	long accountno;
	Account(long accountno,String nameString){
		super(nameString);
		this.accountno=accountno;
		
	}
	public void accountDetails() {
		System.out.println("bank name is "+nameString+" account no is:"+accountno);
	}
}
class Saving extends Account{
	long savingsamount;
	public Saving(long savingsamount,String namString,long accountno) {
		super(accountno,namString);
		this.savingsamount=savingsamount;
	}
	public void savingDetails() {
		System.out.println("bank name is "+nameString+  " bank no is "+accountno+  "  savings amount is "+savingsamount);
	}
}

public class DHybridInheritance {
	public static void main(String[] args) {
		Bank bank=new Bank("SBI");
		bank.BankDetails();
		Account account=new Account(123456789, "Sbi");
		account.accountDetails();
		Saving saving=new Saving(20000, "Sbi" ,123456);
		saving.savingDetails();
		Loan loan=new Loan(3000, "HDFC");
		loan.loanDetails();
		
	}

}
