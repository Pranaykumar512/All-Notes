package TrainTicketBook;



public class Booking {
	Node listhead;
	Node queuehead;
	Node queuetail;
	int currentticketlength;
	int maxticket;
	public Booking(int maxticket) {
		this.maxticket=maxticket;
		// TODO Auto-generated constructor stub
	}
	public void BookTicket(int id,String name,int age) {
		Passanger passanger=new Passanger(id, name, age);
		Node nn=new Node(passanger);
		
		if(currentticketlength<maxticket) {
			
			if(listhead==null) {
				listhead=nn;
				currentticketlength++;
				return;
			}
			Node tempNode=listhead;
			while(tempNode.next!=null) {
				tempNode=tempNode.next;
			}
			tempNode.next=nn;
			currentticketlength++;
			return;
		}
		else{
			
		if(queuehead==null && queuetail==null) {
			queuehead=nn;
			queuetail=nn;
			return;
		}
		queuetail.next=nn;
		queuetail=nn;
		
		}
		
	}
	public void cancelTicket(int id) {
		Node tempNode=listhead;
		if(tempNode==null) {
			System.out.println("empty");
			return;
		}
		while(tempNode.next.passanger.id!=id) {
			Node prevNode=tempNode.next;
			tempNode=tempNode.next;	
			}
		Node delNode=tempNode.next;
		tempNode.next=tempNode.next.next;
		delNode.next=null;
		Node temp2=queuehead;
		queuehead=queuehead.next;
		temp2.next=listhead;
		listhead=temp2;
		
		
		
		
		
		
		
		
	}
	

}
