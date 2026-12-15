package Lec_37;

// in-order se tree kaise banta hai wo ham seekh rahe hai
public class Binary_Search_Tree {
//	node class bna liya...cuz tree bnana hai toh bnana hi padega
	class Node {
		int val;
		Node left;
		Node right;
	}
	
	private Node root;
//	in-order traversal given hai hame yha pe...array ke form m 
//	yha constructor m ayega onject and CreateTree() ko call karega. 
	public Binary_Search_Tree(int [] in) { 
//		yha pe array and sath m 2 index pass karenge...cuz we know array run time pe reduce ho rha hai
//		yha CreateTree function ko call kar rahe hai 
//		in..array hai ye pass kar diy and starting 0 and ending in.length-1 pass kar diya...taki
//		mid nikal ke array ko reduce kar payenge recursion m 
		root= CreateTree(in, 0, in.length-1);
	}
//	yha array aa gya and start and end aa gya
	private Node CreateTree(int [] in, int si, int ei) {
//		base case
//		mtlb data khtm ho gya sara data tree banane m use ho gya
		if(si>ei) {
			return null;
		}
		
//		sabse pehle mid nikalenge 
		int mid = (si+ei)/2;
//		node bnate hai and usme mid ka data fit karte hai
		Node nn = new Node();
		nn.val = in[mid];
//		ab left ka call lagate hai
//		start se leke mid-1 tak
		nn.left = CreateTree(in, si, mid-1);
//		right ka call lagayenge
//		mid+1 se leke end tak
		nn.right = CreateTree(in, mid+1, ei);
		return nn;
	}
//		tree ka display waisa hi likhenge jaisa binary tree wala likh hai
}






