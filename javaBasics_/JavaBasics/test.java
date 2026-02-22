package javaBasics_.JavaBasics;

import java.util.Iterator;



public class test {

	

	public static void main(String[] args) {


		int[][][]array= {
				{  // depth 0
				{20,30,40}, 
				{50,60,70}
		        }, 
				{ // depth 1
				{80,90,100}, 
				{110,120,130}
				}
				
	};
		
		 int totalRows = 0;
		    int totalColumns = 0;
	
		 // Print depth count
		System.out.println("Debth count :" + array.length);
		 // Loop through 3D array
		for (int depth = 0; depth < array.length; depth++) {
			  int rowCount = array[depth].length; // number of rows in this depth
		        int colCount = array[depth][0].length; // number of columns in first row
		        System.out.println("Depth " + depth + " → Rows: " + rowCount + ", Columns: " + colCount);
	       
	        
	     
	        for(int row=0; row<array[depth].length; row++) {
	         totalRows += array[depth].length;
	        	
	        	
	        	for(int col=0; col<array[depth][row].length; col++) {
	        		 totalColumns += array[depth][row].length; // add all columns
	        		System.out.print(array[depth][row][col] + " ");
	        		
	        	}
	        	System.out.println();
	        	
	        }
	    	System.out.println();
	    	
	    
		}
		
		 System.out.println("Total rows across all depths: " + totalRows);
		    System.out.println("Total columns across all depths: " + totalColumns);
			
		}
		
		
	
		
}
	
