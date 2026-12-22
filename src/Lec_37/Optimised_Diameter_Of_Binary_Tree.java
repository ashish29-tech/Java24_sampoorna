package Lec_37;

import Lec_37.Diameter_Of_Binary_Tree.TreeNode;

public class Optimised_Diameter_Of_Binary_Tree {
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
	
//	yha iski time complexity O(n) ho gayi...cuz sara kaam constant...pair m ham value according to formula update kar rahe hai 
	class Solution {
	    public int diameterOfBinaryTree(TreeNode root) {
//	        pair ko yha call karenge
//	    	pure tree ka height and diameter aa chuka hai pair m... yha .dt kiya toh diameter aa jayega
	    	return Diameter(root).dt;
	    }
//	    Ek function bna lete hai
	    public DiaPair Diameter(TreeNode root) {
//	    	base case m return karenge combined value height and diameter ki return karenge pair ke form m
	    	if(root == null) {
	    		return new DiaPair(); //default value height ki -1 and diameter ki 0 return hogi
	    	}
//	    	left dia pair, right dia pair, and self dia pair
	    	DiaPair ldp = Diameter(root.left);
	    	DiaPair rdp = Diameter(root.right);
//	    	self dia pair bna lete hai
	    	DiaPair sdp = new DiaPair();
//	    	pehle height set karenge...height ka formula... left subtree ki height and right subtree ki height ka max + 1
//	    	Apne aap ko root mante hue mere root ki height kya hogi ? 
//	    	left diapair m ek height hogi and right diapair m ek height hogi....in dono height ka max + 1
	    	sdp.ht = Math.max(ldp.ht, rdp.ht) + 1; //yha height calculate kiya hai
//	    	root se paas hone wala diameter...yha pe pair se value le rahe hai
	    	int sd = ldp.ht + rdp.ht + 2;
//	    	pair se puchenge ki diameter bta
	    	sdp.dt = Math.max(sd, Math.max(ldp.dt, rdp.dt));//yha diameter calculate kiya hai
	    	return sdp;
	    }
	    
//	    sabse pehle class bnate hai
//	    ek normal class hai jo 2 values store karegi.
//	    Matlab ab recursion se humein sirf ek integer nahi, balki ek object milega
//	    jisme height aur diameter dono honge.
//	    Example:
//	    	DiaPair dp = new DiaPair();
	    
//	    	Is object mein initially:
//	    	dp.dt = 0
//	    	dp.ht = -1
	    class DiaPair{
//	    	default value set kar di
	    	int dt = 0;
	    	int ht = -1;
	    	
	    }
	}
}
