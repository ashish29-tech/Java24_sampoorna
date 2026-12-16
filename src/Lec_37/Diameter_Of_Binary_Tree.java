package Lec_37;
// https://leetcode.com/problems/diameter-of-binary-tree/
// lh + rh + 2...This formula will be applied at every node.
// Us node ki value rakhni hai jis node se maximum hoga wahi answer.

// Height: Ek node se deepest leaf tak
// Diameter: Kisi bhi 2 nodes ke beech 
// Height hamesha kisi particular node ke perspective se hoti hai, 
// jabki diameter poori tree ke perspective se hota hai. 
// Time complexity: We'll suppose Tree is balanced. So, both sides n/2 nodes. 
// T(n) = T(n/2) + T(n/2) + T(n/2) + T(n/2) + 1....First two T(n/2) for left and right diameter
// and last two T(n/2) is for left and right height. And + 1 is for max wgr nikala toh constant operation.
// T(n) = T(n/2) + T(n/2) + T(n/2) + T(n/2) + 1 ..... ise solve karenge toh 4T(n/2)+1 ayega and finally n*2.
// Reason for n*2 TC is ek baar diameter ke liye tree pe ja rahe hai and ek baar height ke liye. 
// Now we need to do this in O(n). For that we'll make 2 item ka pair class.
public class Diameter_Of_Binary_Tree {
	 public class TreeNode {
		      int val;
		      TreeNode left;
		      TreeNode right;
		      TreeNode() {}
		      TreeNode(int val) { this.val = val; }
		      TreeNode(int val, TreeNode left, TreeNode right) {
		          this.val = val;
		          this.left = left;
		          this.right = right;
		      }
		  }
//		 leaf node and null dono ka diameter 0 hota hai. 
		class Solution {
		    public int diameterOfBinaryTree(TreeNode root) {
//		    	base case
		    	if(root == null) {
		    		return 0;
		    	}
		        
//		    	left and right subtree ka diameter recursion lake dega
		    	int ld = diameterOfBinaryTree(root.left);
		    	int rd = diameterOfBinaryTree(root.right);
//		    	formula laga denge
//		    	sd = self diameter...ld and rd m apni height add kar di
		    	int sd = ht(root.left)+ht(root.right)+2;
//		    	return karenge in teeno ka maximum
//		    	kisi bhi order m kar sakte hai
		    	return Math.max(sd, Math.max(ld, rd));
		    }
//		    pehle height ka code likh lete hai
//		    Height calculate karte waqt hum edges count karte hain, nodes nahi.
		    public int ht(TreeNode root) {
		    	if(root== null) {
//		    		Because we are calculating height in terms of edges.
		    		return -1;
		    	}
//		    	Left aur right subtree ki height recursion se nikalwa lenge.
		    	int lh = ht(root.left);
		    	int rh = ht(root.right);
//		    	Dono mein se maximum height lenge aur current node ke liye +1 kar denge.
//		    	+1 current node se child tak ki edge count karta hai.
		    	return Math.max(lh, rh)+1;
		    }
		}
}











