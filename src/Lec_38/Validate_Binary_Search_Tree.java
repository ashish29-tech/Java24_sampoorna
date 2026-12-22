package Lec_38;
// https://leetcode.com/problems/validate-binary-search-tree/description/
// Time Complexity = O(N)
// We have learnt in previous class..BT..BST hai ya nai iske liye ? In-order traversal nikal ke check kar sakte hai
// if sorted aya in-order traversal toh BST. List m in-order traversal bhar lenge and list ko check kar lenge. 
// But we'll do with other way. Below are the 3 steps need to follow at every node
//1. Left subtree BST hai ya nai, 
//2. Right subtree BST hai ya nahi, 
//3. Left ke max se < root ka data and root < right min...self ke liye
// Ye just upar wala O(N*2) ka solution hoga
// Dusra solution...class bna ke kar le
// Isliye class bna ke karenge cuz hame max ka bhi track rakhna hai and min ka bhi 
// Class ka naam BST Pair...isme boolean type ka BST hai ya nahi
// Isme jab ham class bnayenge toh default value base case wali assign karenge jaise diameter wale question m kiya tha
// Koi null hai toh BST mana jayega...toh boolean isBST = True
// min ko Integer.max se assign kar denge
// max ko Integer.min se assign kar denge
// But leetcode pe constraint m..integer.min and integer.max...tree ka part ban ke baitha hai
// toh hame long m lena padega min and max...taki ham wo value assign kare tree ke andar jo data na ho
public class Validate_Binary_Search_Tree {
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
		 
		class Solution {
		    public boolean isValidBST(TreeNode root) {
//		        hamare paas ek pair ayega but ham pair ke sirf ValidBST ke liye interested honge
		    	return ValidBST(root).isBST;
		    }
//		    ye BSTPair return karega
		    public BSTPair ValidBST(TreeNode root) {
		    	if(root == null) {
//		    		return new pair
		    		return new BSTPair(); 
		    	}
//		    	left, right se pair leke dega
		    	BSTPair lbstp = ValidBST(root.left);
		    	BSTPair rbstp = ValidBST(root.right);
//		    	ek self BST pair banega
		    	BSTPair sbstp = new BSTPair();
//		    	according to formula...diameter question jaisa
//		    	max ke liye...self bst ka maximum. Root ka data and  left bstpair ka data and right bstpair ka data...in dono ka max le lenge
		    	sbstp.max = Math.max(root.val, Math.max(lbstp.max, rbstp.max));
//		    	ab minimum chahiye 
		    	sbstp.min = Math.min(root.val, Math.min(lbstp.min, rbstp.min));
//		    	bst kab banega... left wala bst hona chahiye and right wala bst hona chahiye and khud bhi bst...
//		    	left bst ke max se root ka data bada hona chahiye and root ka data chota hona chahiye right bst ke min se
		    	sbstp.isBST = lbstp.isBST && rbstp.isBST && lbstp.max<root.val && root.val<rbstp.min;
//		    	aur apna pair return kar denge
		    	return sbstp;
		    }
//		    ek ham class bna lete hai
		    class BSTPair{
//		    	isBST ko true set kar diya 
		    	boolean isBST=true;
//		    	max and min ko long m liya
		    	Long min = Long.MAX_VALUE;
		    	Long max = Long.MIN_VALUE;
		    }
		}
}
