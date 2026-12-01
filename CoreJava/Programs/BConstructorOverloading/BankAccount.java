package BConstructorOverloading;

public class BankAccount {
	int accountno;
	String name;
	double balance;
	//no information
	BankAccount(){
		System.out.println("account created");
		
	}
	//only account number
	
	BankAccount(int accountno){
		this.accountno=accountno;
	}
	//account number +name
	BankAccount(int accountno,String name){
		this.accountno=accountno;
		this.name=name;
	}
	//account number +name +balance
	BankAccount(int accountno,String name,double balance){
		this.accountno=accountno;
		this.name=name;
		this.balance=balance;
	}
	//display details
	
	public void display() {
		System.out.println("name:"+name+"\naccountno: "+accountno+"\nbalance: "+balance);
		System.out.println("----------");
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
