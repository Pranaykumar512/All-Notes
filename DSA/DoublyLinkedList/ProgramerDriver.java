package DoublyLinkedList;

public class ProgramerDriver {
	public static void main(String[] args) {
		DoublyLinkedList dll =new DoublyLinkedList();
		dll.addAtEnd(10);
		dll.addAtEnd(20);
		dll.addAtEnd(30);
		dll.addAtBegining(5);
		
		
		
		dll.addAtIndex(3,25);
		dll.addAtIndex(0,4);
		dll.addAtIndex(6, 40);
		dll.forwardPrint();
		
		
		dll.deleteAtBegin();
		dll.deleteAtEnd();
		
		
		dll.forwardPrint();
		System.out.println(dll.length);
		dll.deleteAtIndex(4);
		
		dll.forwardPrint();
//		dll.reverse();
//		dll.forwardPrint();
		dll.updatebyIndex(3,20);
		dll.forwardPrint();
		dll.updateByNewData(0,50);
		dll.forwardPrint();
		
//		AddAtindex(int index,int data)=>two pointers
		
		dll.addAtIndexP(2, 15);
		dll.forwardPrint();
		
		
		System.out.println(dll.getByIndex(2));
		
//		System.out.println(dll.length);
	}

	
	
	
}





















