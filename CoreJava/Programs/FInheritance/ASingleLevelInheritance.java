package FInheritance;
class Scholar{
	String name;
	long phoneNo;
	long aadharNo;
	public Scholar(String name, long phoneNo, long aadharNo) {
		
		this.name = name;
		this.phoneNo = phoneNo;
		this.aadharNo = aadharNo;
	}	
	public void scholarDetails() {
		System.out.println("name: "+name+"\nPhone no: "+phoneNo+"\naadharNo: "+aadharNo);
		System.out.println("------------------------");
	}
}

class HallTicket extends Scholar{
	int hallticketNo;

	public HallTicket(String name, long phoneNo, long aadharNo,int hallticketNo) {
		super(name, phoneNo, aadharNo);
		this.hallticketNo=hallticketNo;
		
	}
	public void hallticketDetails() {
		System.out.println("name: "+name+"\nPhone no: "+phoneNo+"\naadharNo: "+aadharNo+"\nhallticketNO: "+hallticketNo);
		System.out.println("--------------------------");
	}
	
	
	
}

public class ASingleLevelInheritance {
	public static void main(String[] args) {
		Scholar s=new Scholar("bunny", 9502774292l, 301464944130l);
		HallTicket h=new HallTicket("Pranay", 7287883492l, 301878284628l,18753);
		s.scholarDetails();
		h.hallticketDetails();
		
	}

}
