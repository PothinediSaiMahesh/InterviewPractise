package in.nit.sai;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class NewDateTimeAPI {

	public static void main(String[] args) {

       LocalDate dte = LocalDate.now();
       LocalTime time = LocalTime.now();
       LocalDateTime dt = LocalDateTime.now();
       
       System.out.println("Date"+dte);
       System.out.println("Time"+time);
       System.out.println("DateandTime"+dt);
       
    		   
	}

}
