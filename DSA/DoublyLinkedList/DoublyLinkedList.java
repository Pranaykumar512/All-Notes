package DoublyLinkedList;

public class DoublyLinkedList {
	Node head;
	Node tail;
	int length;
	public void addAtEnd(int data) {
		Node nn=new Node(data);
		if(head==null&& tail==null) {
			head=tail=nn;
			length++;
			return;
			
		}
		nn.prev=tail;
		tail.next=nn;
		tail=nn;
		length++;
		
		
	}
	public void addAtBegining(int data) {
		
		Node nn=new Node(data);
		if(head==null && tail==null) {
			head=tail=nn;
			length++;
			return;
		}
		head.prev=nn;
		nn.next=head;
		length++;
		head=nn;
		
	}
	public void forwardPrint() {
		Node temp=head;
		if(head==null && tail==null) {
			System.out.println("boss list is empty");
			return;
		}
		System.out.print("null->");
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.print("null\n");
		
	}
	
	
	public void reversePrint() {
		Node temp=tail;
		if(head==null && tail==null) {
			System.out.println("boss list is empty");
			return;
		}
		
		System.out.print("null->");
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.prev;
			
		}
		System.out.print("null\n");
		
		
	}
	public void addAtIndex(int index, int data) {
		if(index<0 || index>length) {
			System.out.println("invalid index Boss");
			return;
		}
		if(index==0) {
			addAtBegining(data);
			return;
		}
		if(index==length) {
			addAtEnd(data);
			return;
		}
		Node nn=new Node(data);
		Node temp=head;
		for(int i=1;i<index;i++) {
			temp=temp.next;
		}
		nn.prev=temp;
		nn.next=temp.next;
		temp.next=nn;
		nn.next.prev=nn;
		length++;
	
		
	
		
	}
	public void deleteAtBegin() {
		if(head==null) {
			System.out.println("boss list is mt");
		}
		if(head==tail) {
			head=tail=null;
			length--;
		}
		head=head.next;
		head.prev.next=null;
		head.prev=null;
		length--;
		
	}
	public void deleteAtEnd() {
		if(tail==null) {
			System.out.println("boss list is mt");
			return;
		}
		if(head==tail) {
			head=tail=null;
			length--;
			return;
		}
		tail=tail.prev;
		tail.next.prev=null;
		tail.next=null;
		length--;
		
	}
	public void deleteAtIndex(int index) {
		if(index<0 || index>=length) {
			System.out.println("invalid index");
			return;
		}
		if(index==0) {
			deleteAtBegin();
			return;
		}
		if(index==length-1) {
			deleteAtEnd();
			return;
		}
		Node temp=head;
		for(int i=0;i<index;i++) {
			temp=temp.next;
		}
		temp.prev.next=temp.next;
		temp.next.prev=temp.prev;
		temp.prev=null;
		temp.next=null;
		length--;
		
	}
	
	public void reverse() {
		Node ttailNode=tail;
		Node thead=head;
		int count=0;
		while(count<length/2) {
			int data=thead.data;
			thead.data=ttailNode.data;
			ttailNode.data=data;
			thead=thead.next;
			ttailNode=ttailNode.prev;
			count++;
		}
		
		
	}
	public int getByIndex(int index) {
		Node tempNode=head;
		if(index<0 || index>=length) {
			return -1;
		}
		for(int i=0;i<index;i++) {
			tempNode=tempNode.next;
		}
		return tempNode.data;
		
	}
	public void updatebyIndex(int index, int data) {
		Node temp=head;
		for(int i=0;i<index;i++) {
			temp=temp.next;
		}
		temp.data=data;
	
		
	}
	public void updateByNewData(int olddata, int newdata) {
		Node tempNode=head;
		while(true) {
			if(tempNode.data==olddata) {
				tempNode.data=newdata;
				break;
			}
			tempNode=tempNode.next;
			if(tempNode==null) {
				System.out.println("element not found");
				break;
			}
		}
		
	}
	public void addAtIndexP(int index, int data) {
		Node theadNode=head;
		Node tailNode=tail;
		if(index<0 || index>=length) {
			System.out.println("invalid index");
			return;
		}
		Node nn=new Node(data);
		if(index<=length/2) {
			for(int i=0;i<index-1;i++) {
				theadNode=theadNode.next;
				
			}
			nn.prev=theadNode;
			nn.next=theadNode.next;
			nn.next.prev=nn;
			theadNode.next=nn;
			length++;
			
			
			
			
		}else {
			for(int i=0;i<length-index-1;i++) {
				tailNode=tailNode.prev;
			}
			nn.next=tailNode;
			nn.prev=tailNode.prev;
			nn.prev.next=nn;
			tailNode.prev=nn;
			length++;
			
		}
		
	}
	
	

}
