package in.sai.mahesh.multithreading;

import java.util.Arrays;

public class SortingPractise {

	public static void main(String[] args) {
		
		Students[] students = {
				new Students(101,"sai",123),
				new Students(102,"saimahesh",34123),
				new Students(103,"maheshsai",32123),
				new Students(104,"pothineedisai",12123),
				
		};

		  Arrays.sort(students);
		   System.out.println(Arrays.toString(students));
	}

}
