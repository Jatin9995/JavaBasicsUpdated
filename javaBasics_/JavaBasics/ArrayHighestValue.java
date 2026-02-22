package javaBasics_.JavaBasics;

public class ArrayHighestValue {

	public static void main(String[] args) {

int [] numbers= {10,20,30,40,50,60};

		int size = numbers.length;
		System.out.println(size);
		
		 // Assume the first element is the largest
	int max = numbers[0];
	
	// Loop through the array to find the largest value. The loop starts from the second element (i = 1) and compares each element with the current max.
	for (int i=0; i<size; i++) {
		if(numbers[i]>max) { 
			max=numbers[i];
			
	
		}
		
	}
	System.out.println("The highest value in the array is:- " + max);
		
	}
	
//=========================================================================================
	/*
	int[][] array= {{20,30,40}, {50,60,70}, {80,90,10}};
	
	int rowcount = array.length;
	System.out.println("row size :" + rowcount);
	int colcount = array[0].length;
	System.out.println("coulmn size :"+ colcount);
	
	int max = array[0][0];
	int low=array[0][0];
	
	for(int i=0; i<rowcount; i++) {
		for(int j=0; j<colcount; j++) {
			
			int allrowscolumns = array[i][j];
			if(allrowscolumns>max) {
				max=allrowscolumns;
				
			}
			
			if (allrowscolumns<low) {
				low=allrowscolumns;
			}
			
			System.out.print(allrowscolumns + " ");

			
		}
		
		System.out.println();
		
	}


	System.out.println("Highest number of an array :" + max);
	System.out.println("Lowest number of an array :" + low);


}

*/
	
	

}
