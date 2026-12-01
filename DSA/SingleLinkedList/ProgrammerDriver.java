package SingleLinkedList;

public class ProgrammerDriver {
	public static void main(String[] args) {
        LinkedList l1=new LinkedList();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        l1.add(50);
        l1.add(60);

      
        // l1.print();
       l1.addAtIndex(2,25);
  
       l1.print();
       System.out.println("-------------");
       System.out.println( l1.elementAtIndex(-1));
       System.out.println("------");
        l1.addAtBegin(100);
        
       l1.print();
       System.out.println("-------------");
       l1.deleteEleFromBegin();
       
    
        l1.print();
        System.out.println("_______");
        l1.deleteEleLast();
       
        
        System.out.println("--------------");
        l1.print();
              
        System.out.println("--------------");
        System.out.println(l1.length);
         System.out.println("--------------");
        l1.deleteAtIndex(0);
        System.out.println("------");
        l1.print();
        System.out.println(l1.length);
        

    }

}








