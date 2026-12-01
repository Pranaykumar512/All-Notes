package AConstructorChaining;

public class BankAccount {
	int accountno;
	String name;
	double balance;
	//account creation
	BankAccount(){
		System.out.println("account created sucessfully");
	}
	BankAccount(int accountno){
		this.accountno=accountno;
		
	}
	BankAccount(int accountno,String name){
		this(accountno);
		this.name=name;
	}
	BankAccount(int accountno,String name,double balance){
		this(accountno,name);
		this.balance=balance;
	}
	public void display() {
		if(accountno!=0) {
			System.out.println("account Number:"+accountno);
		}
		if(name!=null) {
			System.out.println("name :"+name);
		}
		if(balance!=0.0) {
			System.out.println("balance :"+balance);
		}
		System.out.println("------------------");
	}
	public static void main(String[] args) {
		BankAccount b1=new BankAccount();
		BankAccount b2=new BankAccount(123);
		BankAccount b3=new BankAccount(123,"bunny");
		BankAccount b4=new BankAccount(123,"bunny",5000.0);
		b1.display();
		b2.display();
		b3.display();
		b4.display();
	}
	

}
