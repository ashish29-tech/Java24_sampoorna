package BinarySearch_DoubtClass;

import java.util.Arrays;
import java.util.Scanner;

//https://hack.codingblocks.com/app/contests/5110/102/problem
public class Murthal_Paratha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int p = sc.nextInt();
		int n = sc.nextInt();
		int [] arr = new int [n];
		for(int i = 0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
//		int[] arr = { 2, 1, 3, 4 }; // ye rank wala array
//		int p = 10; // 10 parathe banwane hai
//		Array ko yha se sort kar ke bhejte hai niche 
//		Hame maximum time nikalna hai last index se isliye sort kar rahe hai else koi 
//		jyada fark nai ayega time complexity m sort na bhi kare toh
		Arrays.sort(arr);
		System.out.println(min_time(arr, p));
	}

//	maximum time kise lagega ? jiski rank sabse jyada hai use sabse jyada time lagega...cuz use hi bol denge sare parathe tu bna
	public static int min_time(int[] arr, int p) {
//		r nikal lete hai...sorted array m maximum value last index pe milegi
//		We identified the slowest cook using maximum rank r.
		int r = arr[arr.length - 1];
//		now formula
//		We calculated a guaranteed upper bound on the time required to prepare all parathas.
		int hi = (r * (p * (p + 1))) / 2; //Maximum possible time.
		int lo = 1; // Minimum possible time.
//		ek ans defined kar lete hai jo 0 pe hoga
		int ans =0;
//		now aggressive cows jaisa binary search
		while(lo<=hi) {
//			mid nikalenge
//			int mid = low + (high - low) / 2;
			int mid = (lo+hi)/2;
//			teen cheez bhejenge....rank wala array, kitna paratha banwana hai, and kitne time m banwana hai
//			agr true ayega..to apne aap chal jayega....boolean type ka method
			if(isitpossible(arr, p, mid)) { //f(isitpossible(arr, p, mid == true))..aise bhi likh sakte hai
				ans = mid; //ans mid hoga but
//				ans ko minimise karne ke liye hame hi ko change karna padegs
				hi = mid-1;
			}
			else {
//				lo ko change karna padega
				lo = mid+1;
			}
		}
//		return kar denge ans
		return ans; 
	}

	public static boolean isitpossible(int [] arr, int p, int time) { //mid ko time bna diya
//		
		int count_paratha = 0;
		for(int i = 0; i<arr.length; i++) {
//			add karte rahenge count paratha m
//			ye particular banda jiski rank arr[i] hai...wo is time frame m kitna paratha bana ke lake de dega
//			use add kar lete hai
			count_paratha +=Cook_Paratha(arr[i], time);
//			but pure array pe kyo ghumna...agr array ka count...paratha ke count se jyada nikal gya
			if(count_paratha>=p) {
//				toh mtlb jitna banwana tha ban gya
				return true;
			}
		}
//		nahi bna paya toh return false;
		return false; 
	}
	
//	parathe ka count ke liye function
//	particular person itne time m kitna paratha bna ke dega..un sabko 
	public static int Cook_Paratha(int rank, int time) { //rank and time bhej diya
		int paratha = 1; //1st paratha banane ja raha hai
		int sum = 0; //pehle se 0th time consume kiya hua hai
//		jaise hi sum...time limit se upar jayega toh ruk jao
		while(sum+paratha*rank<=time) {  //0+1*2<=20...if rank is 2 and time is 20 mint. Next time 2+2*2<=20
			sum+=paratha * rank; //0+1*2 = 2 sum m aa gaya...next time... 2+2*2 = 6
			paratha++;
		}
//		nahi bana pa rha jitne banane the toh return paratha -1 
		return paratha-1; 
	}
}
