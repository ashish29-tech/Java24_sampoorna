package Lec_37;
// https://leetcode.com/problems/delete-node-in-a-bst/description/
// Iska Time Complexity O(N) hoga...cuz har node pe ek-ek baar ja rahe hai
public class Delete_Node_in_a_BST {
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
//	  jo delete karna hai pehle wha tak phochna hoga
//	  check karenge left m milega ya right m
//	  
		class Solution {
		    public TreeNode deleteNode(TreeNode root, int key) {
		        if(root == null) {
		        	return null; 
		        }
		    	
//		    	search kar ke jo delete karna hai wha tak phochne ka code likh lete hai
//		   		jaise insert kiya tha waise hi	
//		    	if root ka data chota hai key se mtlb key badi hai toh right chale jana
		    	if(root.val<key) {
//		    		 right side jana and delete kar dena and right m lake 
//		    		remaining ka address attach kar dena
		    		root.right = deleteNode(root.right, key);
		    	}
//		    	root ka data bada hoga ya key choti hogi toh
		    	else if(root.val>key) {
//		    		left m jana
		    		root.left = deleteNode(root.left, key);
		    	}
//		    	3rd choice hogi data ya toh chota hoga ya bada ho gya ya mil gya
		    	
		    	else {
//		    		ye 0 and 1 child dono ke liye kaam karega
//		    		root ka left null hai toh root ka right return kar denge
//		    		jab leaf node hoga toh sabse pehle yahi if chal jayega and uska right return kar dega
//		    		right bhi toh null hi hoga leaf node ke case m ....toh kar do return
		    		if(root.left==null) {
		    			return root.right;
		    		}
//		    		root ka right null hai toh
		    		else if(root.right==null) {
//		    			root ka left return kar denge
		    			return root.left;
		    		}
//		    		yha logic both child ka likhenge
//		    		jis node ke dono child exist karte hai us case m delete karenge hi nai
//		    		jis node ko delete karna hai uske right ke minimum v
//		    		jise bhi delete karna hai and uske dono child exist karte hai toh 
//		    		right ke minimum se data ko replace kar ke delete karo ya 
//		    		left ke maximum se data ko replace kar ke delete kar do
//		    		in dono case m hi binary tree ka structure maintain rahega
		    		else {
//		    		 	sabse pehle max nikala
		    			int max = max(root.left);
//		    			left subtree m ja and jo max nikala use delete kaar and jo bhi address hoga use
		    			root.left = deleteNode(root.left, max);
		    			root.val = max;
		    		}
		    	}
//		    	else m nai jayenge toh root ko return kar denge
		    	return root;
		    }
//		    left ka meximum wala se karte hai
//		    Iske liye kisi bhi tree ka maximum ka code likhna hoga
		    public int max(TreeNode root) {
//		    	jab ham root pe chale gaye toh Minimum return kar denge
		    	if(root == null) {
		    		return Integer.MIN_VALUE;
		    	}
//		    	right se kahenge tu ek data lake de
		    	int r = max(root.right);
//		    	max ko root ka data and right ka value
		    	return Math.max(root.val, r);
		    	
		    }
		}
}
