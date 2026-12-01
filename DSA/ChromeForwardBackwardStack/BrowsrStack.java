package ChromeForwardBackwardStack;

public class BrowsrStack {
	Node currentStack;
	Node historyStack;
	
	public void visit(String data) {
		Node nn=new Node(data);
		if(currentStack==null) {
			currentStack=nn;
			return;
		}
		nn.nextNode=currentStack;
		currentStack=nn;
	}
	 public String reload() {
		 if(currentStack==null) {
			 return null;
			 
		 }
		 return currentStack.dataString;
	 }
	 public void back() {
		 if(currentStack==null) {
			 return;
		 }
		 Node tempNode=currentStack;
		 currentStack=tempNode.nextNode;
		 tempNode.nextNode=null;
		 if(historyStack==null) {
			 historyStack=tempNode;
			return;
		 }
		 tempNode.nextNode=historyStack;
		 historyStack=tempNode;
	 }
	 public void forward() {
		 if(historyStack==null) {
			 return;
			 
		 }
		 Node tempNode=historyStack;
		 historyStack=historyStack.nextNode;
		 if(currentStack==null) {
			 currentStack=tempNode;
			 return;
		 }
		 tempNode.nextNode=currentStack;
		 currentStack=tempNode;
		 
		 
	 }
	 public String reloadString() {
		 if(currentStack==null) {
			 return  null;
		 }
		 return currentStack.dataString;
		
	}
}
