package DoubleEndedQueueImp;

public class DoubleEndedQueue {
	private Node front;
	private Node rear;
	
	

	public void frontenqueue(int data) {
		Node nn=new Node(data);
		if(front==null && rear==null) {
			front =rear=nn;
			return;
		}
		front.prev=nn;
		nn.next=front;
		front=nn;
	}



	public int frontpeek() {
		if(front==null && rear==null) {
			System.out.println("queue is empty");
			return -1;
		}
		return front.data;
		
		
	}

	public void frontdequeue() {
		if(front==null) {
			System.out.println("queue is empty");
			return;
		}
		if(front==rear) {
			front=null;
			rear=null;
			return;
		}
		Node temp=front;
		front=front.next;
		temp.next=null;
		
	}



	public void rearenqueue(int data) {
		Node nn=new Node(data);
		if(front==null && rear==null) {
			front=rear=nn;
			return;
			
		}
		rear.next=nn;
		nn.prev=rear;
		rear=nn;
		
		
	}



	public void reardequeue() {
		if(front==null && rear==null) {
			System.out.println("queue is empty");
			return;
		}
		if(front==rear) {
			front=rear=null;
			return;
		}
		
		rear=rear.prev;
		rear.next.prev=null;
		rear.next=null;
		
		
		
	}



	public int rearpeek() {
		if(front==null && rear==null) {
			System.out.println("queue is empty");
			return -1;
		}
		return rear.data;
		// TODO Auto-generated method stub
		
	}
	
	
	

}
