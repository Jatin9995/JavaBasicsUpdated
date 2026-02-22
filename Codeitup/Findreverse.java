package Codeitup;

import java.util.Scanner;

public class Findreverse {

	public static void main(String[] args) {
		
		
		System.out.println("Enter number to find the reverse");
		Scanner sc= new Scanner(System.in);  //hume kisi bhi no. ka reverse find karna hai to uske liye hamare paas number hona chahea jo hume user deta hai.islye scanner class use kiya hai taaki user se input le sake
		int src = sc.nextInt(); // user jo numnber dega wo hum object src me save kr lenge
		
		int reverse = 0;  //reverse ek variable liya hai taaki compare kr sake and valuye 0 assume ki hai.
		while(src>0) {     // while condition lagaya hai reverse number find karne k liye.
			reverse=(reverse*10) + 	src%10;  // % means modless is used for reminder. src % 10 gives the last digit of the number (src). reverse * 10 shifts the digits of reverse to the left by one place.Adding these two together appends the last digit of src to reverse.
			src=src/10;  //     / means divided by.This removes the last digit from src by dividing it by 10. For example, if src is 123, it becomes 12 after this operation.
			
		
		}
		
		System.out.println("Reverse value:- " + reverse);

	}

}
