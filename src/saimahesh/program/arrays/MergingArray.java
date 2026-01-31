package saimahesh.program.arrays;

import java.util.Arrays;

public class MergingArray {

	public static void main(String[] args) {
		String array1[] =new String[] {"chai","cofee"};
		String array2[] =new String[] {"milk","water"};
		String[] merged = new String[array1.length+array2.length];
		System.arraycopy(array1 , 0, merged, 0, array1.length);
		System.arraycopy(array2 , 0, merged,array1.length,array2.length);
		System.out.println(Arrays.toString(merged));
	}

}
