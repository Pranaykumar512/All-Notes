package DoubleEndedQueueImp;

public class ProgrammerDriver {
	public static void main(String[] args) {
		DoubleEndedQueue dqueue=new DoubleEndedQueue();
		dqueue.frontenqueue(10);
		dqueue.frontenqueue(20);
		dqueue.frontenqueue(30);
		System.out.println(dqueue.frontpeek());
		dqueue.frontdequeue();
		System.out.println(dqueue.frontpeek());
		dqueue.frontdequeue();
		System.out.println(dqueue.frontpeek());
		dqueue.frontdequeue();
		System.out.println(dqueue.frontpeek());
		dqueue.frontenqueue(10);
		dqueue.frontenqueue(20);
		dqueue.frontenqueue(30);
		System.out.println(dqueue.frontpeek());
		
		
		dqueue.rearenqueue(5);
		
		dqueue.reardequeue();
		System.out.println(dqueue.rearpeek());
		dqueue.reardequeue();
		System.out.println(dqueue.rearpeek());
	}

}
