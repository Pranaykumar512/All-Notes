package TrainTicketBook;

public class ProgramDriver {
public static void main(String[] args) {
	Booking booking=new Booking(5);
	booking.BookTicket(101, "allen",23);
	booking.BookTicket(102, "allen",23);
	booking.BookTicket(103, "allen",23);
	booking.BookTicket(104, "allen",23);
	booking.BookTicket(105, "allen",23);
	booking.BookTicket(106, "Bunny",23);
	booking.BookTicket(107, "haha",23);
	booking.BookTicket(108, "haha",23);
	
	booking.cancelTicket(102);
	booking.cancelTicket(103);
	booking.cancelTicket(101);
	booking.cancelTicket(108);
	System.out.println(booking.listhead.passanger.id);
	System.out.println(booking.listhead.next.passanger.id);
	System.out.println(booking.listhead.next.next.passanger.id);
	System.out.println(booking.listhead.next.next.next.passanger.id);
	System.out.println(booking.listhead.next.next.next.next.passanger.id);
//	System.out.println(booking.listhead.next.next.next.next.next.passanger.id);
//	System.out.println(booking.listhead.next.next.next.next.next.next.passanger.id);
//	System.out.println(booking.listhead.next.next.next.next.next.next.next.passanger.id);
}
}
 