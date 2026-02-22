package Codeitup;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		//https://www.youtube.com/watch?v=v1_XlrbsJKY
		
		//prime numbers have exactly two divisors: 1 and themselves).

		System.out.println("Enter number to check Prime number");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		// maan lo ki n ki value 7 hai example k liye. hume pata nahi hai ki kitne factors hai n ke. islye humne count naam ka variable liya hai jiski jiski value 0 le hai.
		int count=0;  // To count the number of divisors
		int i=1; // initialize kiya. i ko 1 value assign ki check karne k liye ki 7, 1 se divided hai ki nahi.

		 // Loop to check divisors
		while (i<=n) {   // i ki value 1 hai and n ki value 7 hai
			if (n % i==0) {    //means ki agar n ko i se divide kare or reminder 0 aaye to condition true hogi and count=count+1 condition execute hoga.
				count=count+1;   // agar reminder 0 hoga tabhi ye statement execute hogi warna nahi. Increment count if i is a divisor
				
			}
			
			i=i+1;  // Increment i in every iteration
		
		}
			

        // Check if the number is prime after the loop finishes

			if (count==2) {
				System.out.println("Prime number");			
			}else {
				System.out.println("Not Prime Number");
			}


		}

	}

	


