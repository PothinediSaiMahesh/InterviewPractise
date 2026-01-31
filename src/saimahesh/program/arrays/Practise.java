
  package saimahesh.program.arrays;

import java.util.Arrays;

public class Practise {
  
  public static void main(String[] args){ 
	 // int num1[] = new int[]{1,2,3,4,5};
		/*
		 * int sum=0; for(int num :num1) { sum +=num; } System.out.println(sum);
		 */
  
		/*
		 * int total=0; for(int num : num1) { total +=num; } int average=
		 * total/num1.length; System.out.println(average);
		 */
		/*
		 * String array1[] = {"chai","coffee,lassi"}; String array2[] =
		 * {"tea","buttermilk"}; String merged[] = new
		 * String[array1.length+array2.length];
		 * 
		 * System.arraycopy(array1, 0, merged, 0, array1.length);
		 * System.arraycopy(array2, 0, merged, array1.length,array2.length);
		 * System.out.println(Arrays.toString(merged));
		 */
	  
	  int numbers [] = {56,78,97,78,45};
	  int max =numbers[0];
	  int maxIndex =0;
	  for(int i=1;i<numbers.length;i++) {
		  if(numbers[i]>max) {
			  max =numbers[i];
			  maxIndex =i;
			  
		  }
		  System.out.println("max no is"+max+"index is "+maxIndex);
	  }
  }
  }
 
