package CPlayning_Objects;

class Fruits{
	int price;
	static String name="apple";
	String shopName;
	Fruits(int price,String shopName){
		this.shopName=shopName;
		this.price=price;
	}
	public static void BestToBuy(Fruits f1,Fruits f2) {
		if(f1.price>f2.price) {
			System.out.println("for fruits  "+name+"  is cheaper at shop  "+f2.shopName);
			
		}else {
			System.out.println("for fruits  "+name+"  is cheaper at shop  "+f1.shopName);
		}
		
	}
}

public class PassObject_caller_called {
	public static void main(String[] args) {
		Fruits f1=new Fruits(2000,"A");
		Fruits f2=new Fruits(1000,"B");
		Fruits.BestToBuy(f1,f2);
		
		
	}
	

}
