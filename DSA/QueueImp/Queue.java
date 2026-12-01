package QueueImp;

public class Queue {
	Node front;
	Node back;
	public void enqueue(int data) {
		Node nn=new Node(data);
		if(front==null && back==null) {
			front=back=nn;
			return;
		}
		front.prev=nn;
		nn.next=front;
		front=nn;
		
		
	}
	public int peek() {
		if(back==null) {
			System.out.println("queue is empty boss");
				return -1;
		}
		
		return back.data;
	}
	
	
	public void dequeue() {
		if(back==null) {
			System.out.println("booss queue is empty");
			return;
		}
		if(front==back) {
			front=back=null;
			return;
		}
		Node tempNode=back;
		back=back.prev;
		back.next=null;
		tempNode.prev=null;
		
		
	}
	
	

}
