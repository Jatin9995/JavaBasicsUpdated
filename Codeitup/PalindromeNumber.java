package Codeitup;

import java.util.Scanner;

public class PalindromeNumber {


	public static void main(String[] args) {

//A palindrome is a word, number, phrase, or sequence that is the same when reversed.

/*Examples (Numbers):
		121 → reversed is 121 ✅

		12321 → reversed is 12321 ✅

		123 → reversed is 321 ❌ (Not a palindrome)
*/
		
		
		System.out.println("Enter the original number");
		Scanner sc=new Scanner(System.in);
		int	src=sc.nextInt();

		int originalNumber = src; // Store the original number for comparison later
		int	Reverse=0;  



		while(src>0) {
			Reverse=(Reverse*10) + src%10;
			src=src/10;
		}

		// Display the reversed number
		System.out.println("Reverse value:-" + Reverse);

		// Check if the reversed number matches the original number
		if (originalNumber==Reverse) {
			System.out.println("This is a Palindrome");
		}
		else {
			System.out.println("This is not a palindrome");
		}

	}
}
