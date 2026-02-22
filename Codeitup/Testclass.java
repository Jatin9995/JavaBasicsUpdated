package Codeitup;

import java.util.Scanner;

public class Testclass {

	public static void main(String[] args) {

		System.out.println("Enter a number to know that its prime or not");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();


		int count=0;

		for(int i=1; i<=n; i++) {
			if(n%i==0) {
				count++;
			}


		}

		if (count==2) {
			System.out.println("This is a Prime Number");

		}else {
			System.out.println("This is not a prime number");
		}



	}

}