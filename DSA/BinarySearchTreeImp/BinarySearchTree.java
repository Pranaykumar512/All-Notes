package BinarySearchTreeImp;

public class BinarySearchTree {
	Node root;

	public Node insert(Node root, int data) {
		
		if(root==null) {
			return new Node(data);
		}
		if(data<root.data) {
			root.left=insert(root.left, data);
		}
		if(data>root.data) {
			root.right=insert(root.right, data);
		}
		
		return root;
	}

	public boolean isPresent(Node root, int data) {
		if(root==null) {
			return false;
		}
		
		if(root.data==data) {
			return true;
		}
		if(data<root.data) {
			 return isPresent(root.left, data);
		}
		if(data>root.data) {
			 return isPresent(root.right, data);
		}
		
		return false;
	}
		
	public void inorder(Node root) {
		//left root right
		if(root==null) {
			return;
		}
		inorder(root.left);
		System.out.print(root.data+"->");
		inorder(root.right);
		// TODO Auto-generated method stub
		
	}

	public void preOrder(Node root) {
		// root left right
		
		
		
	}

	public void postOrder(Node root) {
		
		
		//left right root
		
		
	}                     
	

}
