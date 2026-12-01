package ERelationShip;

class SpecialEntryDarshan{
	int darshanprice;
	SpecialEntryDarshan(int darshanprice){
		this.darshanprice=darshanprice;
	}
}

class pilgrims{
	String name;
	SpecialEntryDarshan sd;
	public pilgrims(String name) {
		this.name=name;
		
	}
	public void optToSpecialDarshan(int price) {
		sd=new SpecialEntryDarshan(price);
	}
	
	public void pilgrimsDetails() {
		if(name!=null) {
			System.out.println("pilgrims name:"+name);
		}
		if( sd!=null && sd.darshanprice!=0 ) {
			System.out.println("opt to special darshan and price is :"+sd.darshanprice);
		}else {
			System.out.println("pilgrim: "+name+" is not opt to special drashan");
		}
		System.out.println("-------------------");
		
	}
	
}


public class Aggregation {
	public static void main(String[] args) {
		pilgrims p1=new pilgrims("pranay");
		p1.optToSpecialDarshan(500);
		pilgrims p2=new pilgrims("BUnny");
		p2.optToSpecialDarshan(200);
		
		p1.pilgrimsDetails();
		p2.pilgrimsDetails();
		
	}

}
