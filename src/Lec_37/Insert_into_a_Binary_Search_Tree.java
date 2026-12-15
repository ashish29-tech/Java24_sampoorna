package Lec_37;
//https://leetcode.com/problems/diameter-of-binary-tree/
public class Insert_into_a_Binary_Search_Tree {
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

//	Example...suppose 2,3,4,5,7......wala tree jo bna hai. Isme 6 add karna hai toh...
//	Iska Time complexity...O(N) cuz har node pe ek-ek baar ja rahe hai
	class Solution {
		public TreeNode insertIntoBST(TreeNode root, int val) {
//			base case
//			agr null pe chale gaye toh wahi ek correct position jaha data ko lagana tha
//			ham root pe nai laga rahe data wrna tree ke structure ko modify karna padega hame
//			6 add karna hai toh ye toh chalega nai abi...cuz abi null pe nai hai.
			if(root == null) {
				return new TreeNode(val); //yha hm node bna rahe hai and uska address return kar rahe hai
			}
//			root ka data chota hoga val se toh ye if chalega....
//			tree ke sare elements pe jayega
//			15<6 mai chelga
			if(root.val<val) {
//				5 ke time pe toh right m jayenge 6 ke liye...toh ye call hame null pe phocha rha hai
				root.right = insertIntoBST(root.right, val);
			}
//			ya toh bada hoga
//			15 bada hai 6 se toh... left m jayega....
//			15...10 ko bolega...10..7 ko bolega...7...5 ko bolega...
//			now is baar 5 apne right ko bolega cuz BST hai toh apne se bada right...
			else {
//				wrna left m jana chahiye
				root.left = insertIntoBST(root.left, val);
			}
//			apne se upar wale pe return kar rha hai....5 apna address 7 ko bhej rha hai...7 ka call 10 se laga tha toh 10 ko bhejega...and 10 ka 15 ko and 15 bhejega jha se call aya
			return root; 
		}
	}
	
}

















