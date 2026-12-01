package BinarySearchTreeImp;

public class ProgramDriver {
	public static void main(String[] args) {
		BinarySearchTree bsTree=new BinarySearchTree();
		
		bsTree.root=bsTree.insert(bsTree.root,50);
		bsTree.insert(bsTree.root, 70);
		bsTree.insert(bsTree.root, 20);
		bsTree.insert(bsTree.root, 30);
		bsTree.insert(bsTree.root, 90);
		bsTree.insert(bsTree.root, 10);
		bsTree.insert(bsTree.root, 15);
		bsTree.insert(bsTree.root, 5);
		
		System.out.println(bsTree.root.left.data);
		System.out.println(bsTree.root.right.data);
		System.out.println(bsTree.isPresent(bsTree.root,70));
		
		
		bsTree.inorder(bsTree.root);
		bsTree.preOrder(bsTree.root);
		bsTree.postOrder(bsTree.root);
	}

}
