package in.sai.mahesh.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class StudentReport {

	public static void main(String[] args) {
		 List<Student> list = new ArrayList<>();
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of students: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        for (int i = 0; i < n; i++) {
	            System.out.print("Enter ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();
	            System.out.print("Enter Name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter Marks: ");
	            double marks = sc.nextDouble();
	            list.add(new Student(id, name, marks));
	        }

	        Collections.sort(list);
	        System.out.println("\n--- Student Rank List ---");
	        for (Student s : list) {
	            System.out.println("ID: " + s.id + " | Name: " + s.name + " | Marks: " + s.marks);
	        }
	    }
	}