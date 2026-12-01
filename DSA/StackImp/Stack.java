package StackImp;

import java.util.EmptyStackException;

public class Stack {
	private Node head;//head is private because it should not access from another class middle of the stack elements can't be accessed ,private
	int length;
	

	public void push(int data) {
		Node nn=new Node(data);
		if(head==null) {
			head=nn;
			length++;
			return;
			
		}
		nn.next=head;
		head=nn;
		length++;
		
	}


	public int  peek() {
		if(head==null) {
			throw new EmptyStackException();
					
		}
		return head.data;
		
		
	}


	public void pop() {
		if(head==null) {
			throw new EmptyStackException();
		}
		Node tempNode=head;
		head=head.next;
		tempNode.next=null;
		
	}

}
