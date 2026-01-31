package in.sai.abstrac.example.file;

import java.io.File;
import java.io.IOException;

public class FileHandling {
	public static void main(String[] args) {
		
	
	File  f = new File("D:\\resume.txt");
	
	try {
		boolean created = f.createNewFile();
		if(created) {
			System.out.println("file Created Successfully");
		}else {
			System.out.println("File Not Created or File already Exist");
		}
	} catch (IOException e) {
		System.out.println("Error Occuring while creating the file");
		e.printStackTrace();
	}
	   System.out.println(f.canRead());
	   System.out.println(f.canWrite());
	 
	}
	

	}
	

	
	

