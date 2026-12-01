package DEncapsulation;
class Ticket{
	private int ticket_id;
	private String destination;
	
	public void setTicket_id(int id) {
		this.ticket_id=id;
	}
	
	public int getTicket_id() {
		return ticket_id;
	}
	
	public void setDestination(String destination) {
		this.destination=destination;
	}
	
	public String getDestination() {
		return destination;
	}
}

public class MetroTicket {
	public static void main(String[] args) {
		Ticket t1=new Ticket();
		t1.setTicket_id(20);
		t1.setDestination("nalgonda");
		System.out.println(t1.getTicket_id());
		System.out.println(t1.getDestination());
	}

}
