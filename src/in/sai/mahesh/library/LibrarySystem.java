package in.sai.mahesh.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibrarySystem {
	static List<Book> books = new ArrayList<>();

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	while(true) {
		System.out.println("\n1.1Add Book 2.IsuueBooks 3.Return Books 4.view Books  5.Exit");
		int choice = sc.nextInt();
		
		switch(choice) {
		//Add Book
		case 1:
			System.out.println("Enter Book Id");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Title");
			String title = sc.nextLine();
			System.out.println("Enter Author");
			String author = sc.nextLine();
			books.add(new Book(id,title,author));
			System.out.println("Book Added Successfully");
			break;	
		case 2: 
			System.out.println("Enter Book Id to issue");
			id  = sc.nextInt();
			issuBook(id);
			break;
		case 3:
			System.out.println("Enter book id to return ");
			id = sc.nextInt();
			returnBook(id);
			break;
		case 4:
			viewBooks();
			break;
		case 5:
			System.out.println("Thank you for enrolling.!Visit Again");
			sc.close();
			System.exit(0);
			
		}
	}
		
		

	}

	private static void returnBook(int id) {
		for(Book b : books) {
			if(b.id == id && b.isIssued) {
				b.isIssued = false;
				System.out.println("Book Returned Successfully");
				return;
			}
		}
		 System.out.println("Invalid book id");
		
	}
	   public static void viewBooks() {
		  
		   for(Book b : books) {
	   System.out.println("Book id "+b.id+"Book Title"+b.title+"Book Author"+b.title+"Book Issued"+b.isIssued);
	   
		   }
	   }

	private static void issuBook(int id) {
		for(Book b : books) {
			if(b.id == id && !b.isIssued) {
				b.isIssued = true;
				System.out.println("Book Issued Successfully");
				return;
			}
		}
		
	}

}
