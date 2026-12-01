package CPlayning_Objects;

class Mobile{
	String brand ;
	double price;
	
	public Mobile(String brand,double price) {
		this.price=price;
		
		this.brand=brand;
		
	}
	
	public void cheapestMobile(Mobile m2) {
		if(this.price<m2.price) {
			System.out.println(this.price+" is cheaper "+this.brand);
		}
		else {
			System.out.println(m2.price+" is cheaper "+m2.brand);
		}
	}
}

public class PassObj_called_caller {
	//Factory method
	public static Mobile createMobile(String brand,double price) {
		return new Mobile(brand, price);
	}
	public static void main(String[] args) {
		Mobile m1=createMobile("mi", 10000.0);
		Mobile m2=createMobile("samsung", 20000);
		m1.cheapestMobile(m2);
	}

}
