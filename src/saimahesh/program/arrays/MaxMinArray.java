package saimahesh.program.arrays;

public class MaxMinArray {
	
	  public static void main(String[] args) {
		
		  int num [] = {12,243,45,67};
		  
		  int max = num[0];
		  int min = num[0];
		  
		  for(int i=0;i<num.length;i++) {
			  if(num[i] > max) max = num[i];
			  if(num[i] < min) min = num[i];
			  
			  
			  
				  
			  }
		   System.out.println("Maximim nuber"+max+"Minimun Number"+min);
		  }
	}


