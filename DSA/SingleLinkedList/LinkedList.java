package SingleLinkedList;

public class LinkedList {
	 Node head;
	    int length;
	    public void add(int data){
	        Node n=new Node(data);
	        if(head==null){
	            head=n;
	            length++;
	            return;
	        }
	        Node temp=head;
	        while(temp.next!=null){
	            temp=temp.next;
	        }
	        temp.next=n;
	        length++;
	    }
	    public void print(){
	        Node temp=head;
	        if(temp==null){
	            System.out.println("list is empty");
	        }
	        while(temp!=null){
	            
	            System.out.print(temp.data+"->");
	            temp=temp.next;
	        }
	        System.out.print("null\n");
	    }
	    public void addAtIndex(int index,int data){
	        
	        Node nn=new Node(data);
	        if(index<0 || index>length){
	            System.out.println("Invalid Index");
	            return;
	        }
	        if(index==0){
	            Node temp=head;
	            head=nn;
	            nn.next=temp;
	            length++;
	            return;
	        }
	        Node temp=head;
	        for(int i=0;i<index-1;i++){
	            temp=temp.next;

	        }
	        Node tempnext=temp.next;
	        temp.next=nn;
	        nn.next=tempnext;
	        length++;
	    }
	    public int elementAtIndex(int index){
	       
	        Node temp=head;
	        if(index<0||index>length){
	           
	            return 0 ;
	        }
	        for(int i=0;i<index;i++){
	            temp=temp.next;
	        }
	        return temp.data;


	    }
	    public void addAtBegin(int data){
	        
	        Node nn=new Node(data);
	        if(head==null){
	            head=nn;
	            length++;
	            return;

	        }
	        Node temp=head;
	        head=nn;
	        nn.next=temp;
	        length++;
	    }

	    public void deleteEleFromBegin(){
	        if(head==null){
	            System.out.println("List is empty");
	            return;
	        }
	        Node temp=head;
	        head=head.next;
	        temp.next=null;
	        length--;
	    }
	    public void deleteEleLast(){
	        Node temp=head;
	        if(temp==null){
	            System.out.println("List is empty");
	           return;
	        }

	       for(int i=0;i<length-2;i++){
	        temp=temp.next;

	       }
	       temp.next=null;
	       System.out.println(temp.data);
	        length--;
	        
	    }

	    public void deleteAtIndex(int index){
	        Node temp=head;
	        if(index>length || index<0){
	            System.out.println("invalid index");
	            return;
	        }
	        if(index==0){
	            System.out.println(head.data);
	            deleteEleFromBegin();
	            return;


	        }
	        for(int i=1;i<index;i++){
	            temp=temp.next;
	        }
	        Node tempnext=temp.next.next;
	        int deleteele=temp.next.data;
	        temp.next.next=null;
	        temp.next=tempnext;
	        length--;
	        System.out.println("deleted element is:"+deleteele);

	        
	    }

}
