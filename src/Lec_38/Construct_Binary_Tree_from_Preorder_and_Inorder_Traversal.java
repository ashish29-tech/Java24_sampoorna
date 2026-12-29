package Lec_38;

//https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/description/
public class Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal {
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

	// preorder = Root, left, right
	// Inorder = Left, root, right
	// Pre order ka 1st node will always be a root node. And sincce in the given
	// example...in preorder m 3 root ban gya toh..in order m 3 ke pehle wala left m
	// jayega and 3 ke baad wala right m
	// similarly inorder m 9 left m gya toh preorder m 3 ke baad 9 left m jayega and
	// remaining right m jayega
	// root bnane ke baad hame division karna hoga...division inorder ke help se
	// karenge
	// in order m node ko dhundenge...then left wala left m jayega and right wala
	// right m jayega
	// preorder ka pehle node root banega...same element jo root bna use inorder m
	// dekho...and uske left m sare elements left m jayenge and right wale right m
	// jayenge...
	// count kar lo inorder m kitne left jayenge and right m kitne jayenge...utne
	// elements mark kar do preorder m...L and R. And similarly preorder se ek-ek
	// karke element uthao and inorder se check karo and tree bnao.
	// In other words
	// Preorder ka pehla element root banega.
	// Same element ko inorder mein search karenge.
	// Inorder mein root ke left ke saare elements left subtree mein jayenge.
	// Inorder mein root ke right ke saare elements right subtree mein jayenge.
	// Inorder se left aur right elements ki count nikalenge.
	// Preorder mein bhi utne elements left aur right subtree ke honge.
	// Preorder tells us WHO IS THE ROOT.
	// Inorder tells us WHO GOES TO LEFT AND WHO GOES TO RIGHT.
	// Left subtree ki count se preorder ko divide kar sakte hain.
	// Same process recursively repeat hoga.
	class Solution {
		public TreeNode buildTree(int[] preorder, int[] inorder) {
//			create tree ko call karte hai
			return Create(preorder, inorder, 0, preorder.length-1, 0, inorder.length-1);
			
		}
//		pehle searching ka code likh lete hai...Tree m search karna hoga.
//		pre order wala nd aray and in order wala aray...dono ka index paas karene lo and hi..
//		plo: preorder low, int phi: preorder high, int ilo: inorder low, int ihi: inorder highs
//		index pass kiya cuz run time m array ko reduce karna hai 
		public TreeNode Create(int[] pre, int[] in, int plo, int phi, int ilo, int ihi) {
//			base case
//			koi bhi ek range se bahar chala gya...lo aage nikal gya kisi ka bhi...
			if(plo>phi || ilo>ihi) {
//				us case m null return kar denge
				return null;
			}
			
//			preorder ke pehle node ko root bna do
			TreeNode n = new TreeNode(pre[plo]);
//			now inorder m ye index kon se index pe hai ye pta karna hai...iske liye searching ka code lagayenge
//			linear search laga lete hai....inorder wale array m ilo se lekar ihi ke beech m ye(pre[plo] wala value search kar ke leke aa kha hai
			int idx = Search(in, ilo, ihi, pre[plo]);
//			pehle count nikal lete hai ....ei-si means idx-ilo
			int c = idx-ilo;
//			left, right ka call lagana hai...
//			inorder m....left m start se leke idx-1 tak bhejenge...and right m idx+1 se n tak bhejenge...
//			ek aage se start karenge..pehla node ke aage se and jo count hai wha tak jayenge
			n.left=Create(pre, in, plo+1, plo+c, ilo, idx-1);
//			jha pe value khtm ho rahi hai uske just aage se start karenge and end tak jayenge..
			n.right=Create(pre, in, plo+c+1, phi, idx+1, ihi);
			return n; 
		}
//		linear seach ka code likh lete hai
		private int Search(int[] in, int ilo, int ihi, int item) {
//			ek loop chalate hai ilo se leke ihi tak ka...jo range hoga usi m searching karenge ham
			for(int i = ilo; i<=ihi; i++) { //range m chal rahe hai isliye pura lena padega isliye equality ka sign
//				if inorder ka item..item ke barabar mil gya toh mtlb data mil gya linear search ke through
//				wo index no. return kar denge
				if(in[i]==item) {
					return i;
				}
			}
			return 0; //bss safe side kel iye likh diya hai cuz return toh loop se higa...data toh mil hi jana hai upar for loop m 
		}
		
	}
}
