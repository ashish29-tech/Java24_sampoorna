package Lec_38;

import Lec_38.Validate_Binary_Search_Tree.Solution.BSTPair;

public class Maximum_Sum_BST_in_Binary_Tree {
	public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}
//  ek binary tree ke andar bhot sare subtree honge jo BST banega 
// us wale portion ka sum btana hai jo maximum hai...
// Tree ke andar value -ve bhi ho sakta hai mentioned hai constraints m...
// hamare paas ek overall tree ka sum hoga jo 0 pe set hoga
// and ek ans hoga jise ham - infinity pe set kar denge
//	Time complexity : O(N)
	class Solution {
		public int maxSumBST(TreeNode root) {
//			yha jab pair call karenge...class m pair bnate chalenge and manually value update karte chalenge
			return ValidBST(root).ans; 
		} 

//		this code is copy paste from validate binary search tree
		public BSTPair ValidBST(TreeNode root) {
			if (root == null) {
				return new BSTPair();
			}
			BSTPair lbstp = ValidBST(root.left);
			BSTPair rbstp = ValidBST(root.right);
			BSTPair sbstp = new BSTPair();
			sbstp.max = Math.max(root.val, Math.max(lbstp.max, rbstp.max));
			sbstp.min = Math.min(root.val, Math.min(lbstp.min, rbstp.min));
//			ek sum le lete hai..sum kya hoga irrespective ye bst hai ya nai ...left tree ka sum and right tree ka sum + root ka data
//			ye toh sum ho gya...yha pure tree ka complete sum nikal rahe hai
			sbstp.sum = lbstp.sum+rbstp.sum+root.val;
			sbstp.isBST = lbstp.isBST && rbstp.isBST && lbstp.max < root.val && root.val < rbstp.min;
//			ans ki baat karte hai
			if(sbstp.isBST) {
//				bst hai toh left ka ans, right ka ans and pure tree ka sum....in teeno ka maximum
//				pure tree ka sum and left, right ans...in teeno ka max
				sbstp.ans = Math.max(sbstp.sum, Math.max(lbstp.ans, rbstp.ans));
				
			}
			else {
//				agr ye bst nai hai toh pure sum se .... pure tree se kuch kaam nai hai..we need only left and right ke ans ka max
				sbstp.ans = Math.max(lbstp.ans, rbstp.ans);
			}
			return  sbstp;
		}
		class BSTPair {
			boolean isBST = true;
			Long min = Long.MAX_VALUE;
			Long max = Long.MIN_VALUE;
			int sum = 0; //ye complete tree ka sum track kar raha hai
//			ans ko 0 se initialize karte hai
			int ans = 0; //ye update kar rha hai..only maximum sum of bst
		}
	}
}
