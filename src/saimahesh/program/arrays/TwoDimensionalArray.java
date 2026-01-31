package saimahesh.program.arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		int [][] arr = new int[3][4];
		arr[0][0]=17;
		arr[0][1]=21;
		arr[0][2]=21;
		arr[1][0]=67;
		arr[1][1]=98;
		arr[1][2]=21;
		arr[2][0]=23;
		arr[2][1]=43;
		arr[2][2]=21;
		for(int i =0;i<arr.length;i++) {
			int[] singlerow =arr[i];
			for(int j=0;j<singlerow.length;j++) {
				System.out.print(singlerow[j]+"  ");
				
			}
			System.out.println(" ");
		}
		
	}

}
