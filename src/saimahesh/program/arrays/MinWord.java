package saimahesh.program.arrays;

public class MinWord {

	public static void main(String[] args) {
	   String words [] = {"sai","mahesh","pothineedi","agarthpalem"};
	   String minWord = words[0];
	   int minIndex=0;
	   for(int i=1;i<words.length;i++) {
		   if(words[i].length()<minWord.length()) {
			   minWord =words[i];
			   minIndex=i;
		   }
	   }
	   System.out.println("Min length word is "+minWord +" and index is "+minIndex);

	}

}
