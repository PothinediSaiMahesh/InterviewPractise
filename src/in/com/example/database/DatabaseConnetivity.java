package in.com.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnetivity {

	public static void main(String[] args) throws SQLException {
		
	try {
		//Load Driver
		Class.forName("com.mysql.jdbc.Driver");
		//EstablishConnetion
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "Saimahesh@12345678");
		//create statement
		
		Statement st = con.createStatement();
		//Execute The query
		ResultSet rs =  st.executeQuery("select * from course");
		
		//close the connection
		
		//process the result 
		
		while(rs.next()) {
			System.out.println(rs.getInt(1)+"  "+rs.getInt(2));
		}
		con.close();
		
		
	} catch (ClassNotFoundException e) {
		
		e.printStackTrace();
	}

	}

}
