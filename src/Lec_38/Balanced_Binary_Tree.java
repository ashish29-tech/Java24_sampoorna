package Lec_38;
// https://leetcode.com/problems/balanced-binary-tree/
// just like diameter ki trah hai ye question bhi
// left wala balance hona chahiye and right wala balanced hona chahiye...
// har node pe definition lagana padega...
// and khud bhi balanced hona chahiye...
// left tree ki height and right tree ki height ka absolute diff...| left + right | <=1 hona chahiye... absolute diff means 
// mod le lenge math.abs ...jaise math m hota hai mod waise hi programming m Math.abs hota hai
// abs is a library which makes negative number positive...
// jaise diameter wale question m height chahiye tha, left and right diameter chahiye tha...toh uski time complexity: n*2
// yha bhi left bhi balanced, right bhi balanced and height bhi
// class banega isBoolean..and height banegi -1 
public class Balanced_Binary_Tree {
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
		 
//		 class Solution {
//			    public boolean isBalanced(TreeNode root) {
//			        
//			    }
//			}
}
