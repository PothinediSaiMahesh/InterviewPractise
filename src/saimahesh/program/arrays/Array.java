package saimahesh.program.arrays;

import java.util.Arrays;

public class Array {

	public static void main(String[] args) {
		
		
       int [] arr = {12,13,14,15,16,17,18};
       
		int k = 2;

		for (int i = 0; i < k; i++) {
		    int first = arr[0];
		    for (int j = 0; j < arr.length - 1; j++) {
		        arr[j] = arr[j + 1];
		    }
		    arr[arr.length - 1] = first;
		}
		 System.out.println(Arrays.toString(arr));
	}
	  
}