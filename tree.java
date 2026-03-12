import java.util.LinkedList;

import java.util.Queue;




class Tnode{

	int data;

	Tnode left;

	Tnode right;

	Tnode(int value){

		data=value;

	}

}

class tree {

		void inorder(Tnode root) {

			if(root==null)return;

			inorder(root.left);

			System.out.println(root.data);

			inorder(root.right);

		}

		void preorder(Tnode root) {

			if(root==null)return;

			System.out.println(root.data);

			preorder(root.left);

			preorder(root.right);

		}

		void postorder(Tnode root) {

			if(root==null)return;

			postorder(root.left);

			postorder(root.right);

			System.out.println(root.data);

		}

		void level(Tnode root) {

			if(root==null)return;

			Queue<Tnode> t = new LinkedList<>();

			t.offer(root);

			while(!t.isEmpty()) {

				Tnode temp = t.poll();




				System.out.println(temp.data);

				if(temp.left!=null)

					t.offer(temp.left);

				if(temp.right!=null)

					t.offer(temp.right);

			}

		}

		Tnode BST (Tnode root,int value) {

			if(root==null) {

				return new Tnode(value);

			}

			if(value<root.data) {

				root.left=BST(root.left,value);

			}

			else if(value>root.data) {

				root.right=BST(root.right,value);

			}

			return root;

		}

		int depth(Tnode root) {

			if(root==null) {

				return 0;

			}

			int left = depth(root.left);

			int right = depth(root.right);
            return Math.max(left, right)+1;

		}

		int height(Tnode root) {

			if(root==null) {

				return -1;

			}

			int left = height(root.left);

			int right = height(root.right);

			return Math.max(left, right)+1;

		}




	public static void main(String[] args) {

		tree ob = new tree();

		Tnode root=null;

		root=ob.BST(root, 10);

		root=ob.BST(root, 5);

		root=ob.BST(root, 20);

		root=ob.BST(root, 4);

//		ob.inorder(root);

		ob.level(root);

		System.out.println("Depth="+ob.depth(root));

	}

}


