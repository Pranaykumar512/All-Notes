package BinaryTreeImp;

public class ProgramDriver {
	public static void main(String[] args) {
		Node root=null;
		if(root==null) {
			root=new Node(10);
		}
		
		if(root==null) {
			root=new Node(20);
		}else {
			root.left=new Node(20);
		}
		
		if(root==null) {
			root=new Node(30);
		}else {
			root.right=new Node(30);
		}
		
		System.out.println(root.data);
		System.out.println(root.left.data);
		System.out.println(root.right.data);
		
		
	}

}
