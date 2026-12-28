package Lec_38;

public class Binary_Tree_Cameras {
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
		 

		//  jab bhi minimum requirement ho ya question m minimum or maximum ki baat ho toh upar tree se mat start karna
		// pehle left subtree and right subtree ki requirement dekhna....then think of root
		// 3 state hogi...ya toh camera ki requirement hogi, ya nahi hogi, ya toh covered hoga
		// 1 means has camera, -1 means requirement hai, 0 means covered hai
		// leaf node always return a requirement...means -1 cuz bachhe toh null honge iske and null means covered hai and ise apne baap se requirement hogi cuz ye covered toh hai nai...
		// Is question ko DP se bhi karte hai bande
		class Solution {
//			alag se bna liya count camera
			int Camera = 0;
			
		    public int minCameraCover(TreeNode root) {
//		    	agr root pe requirement aya toh
		       int c = minCamera(root);
//		       if root ki value -1 hai toh
		       if(c == -1) {
		    	   Camera++; 
		       }
		        return Camera; 
		    }
//		    ek function bnate hai
		    public int minCamera(TreeNode root) {
//		    	base case null means covered mana jayega
		    	if(root == null) {
		    		return 0; //means covered 
		    	}
//		    	left and right se state mangate hai
		    	int l = minCamera(root.left);
		    	int r = minCamera(root.right);
//		    	if left ya right m se koi bhi ek ko camera ki requirement hogi then we'll have to set up camera as a parent
		    	if(l==-1 || r==-1) {
		    		Camera++;
		    		return 1; //means mere m camera hai return kar diya
		    	}
//		    	yha pe ane ka mtlb hai ki upar wala if nai chala mtlb ya toh dono left or right dono covered honge ya dono ke paas camera hoga
//		    	now 2nd state
//		    	dono m se kisi ne bhi bol diya camera hai toh means ye covered hai
		    	else if(l == 1 || r == 1) {
		    		return 0; //root covered hai toh 0 return
		    	}
		    	else {
//		    		both child covered hai...kisi ke paas camera nai hai...na hi requirement hai
		    		return -1;
		    	}
		    }
		}
}
