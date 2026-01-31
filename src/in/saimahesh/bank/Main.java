package in.saimahesh.bank;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Hello What is your name");
		String name = sc.nextLine();
		System.out.println("Hello %s,How are you ?"+name);
		String about = sc.nextLine();
		System.out.println("May I knowyour age");
		int age = sc.nextInt();
		System.out.println("Thak you ,Vist Again "+name);
		

	}

}
