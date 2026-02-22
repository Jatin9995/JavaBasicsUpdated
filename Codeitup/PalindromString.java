package Codeitup;

import java.util.Scanner;


public class PalindromString {

	public static void main(String[] args) {
		System.out.println("Enter a string to check if it is a palindrome:");
		String originalString=new String();
		Scanner sc=new Scanner(System.in);  
		originalString = sc.nextLine();    // Read the input as a string and store it in src
		int i,j,flag;  //take 3 variables which denote the index
		
		i=0;  // i denote 1st index of the name "MADAM". total index in name is 01234.
		j=originalString.length()-1;   // j denote the last index of the name "MADAM" means index 4. but we don't know the last index of the name as name can be change. 
		// so we use j=src.length-1 means ki length to total character ko count karta hai starting from 1 and indexing 0 se start hoti hai. islye -1 kiya hai taaki length indexing k equal ho sake
		flag=0; //flag naam ka ek variable liya. flag 0 hoga to means ki palindrom hai warna 1 hoga to palindrome nahi hai.
		
		// Check if the string is a palindrome
		while (i<j) {
			if (originalString.charAt(i)!=originalString.charAt(j)) {
				flag=1;
				System.out.println("This is not a palindrome");
				 break; // Exit the loop early
				
			}
			
		
			
			i++; // Move to the next character from the start
            j--; // Move to the next character from the end
            
	}
		// Print the result after the loop ends
//			if (flag==0) {
//				System.out.println("It is a Palindrom");
//			} else {
//				System.out.println("It is not a palindrom");
//			}
		
	if (originalString.charAt(i)==originalString.charAt(j)) {
		flag=0;
		System.out.println(" test This is a Palindrome");
		
		
	}	
			
		}




	}


