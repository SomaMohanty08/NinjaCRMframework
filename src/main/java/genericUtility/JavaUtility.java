package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNum(){
		
		 Random rand= new Random();
		 int num=rand.nextInt(2005);
		 return num;
		
	}
	
	public String getCurrentdate()
	{
		
		Date date= new Date();
       SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
       String currentDate=sim.format(date);
		return currentDate;
       
	}
	
	
	public String getexpecteddate()
	{
		Date date= new Date();
       SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
       sim.format(date);
       Calendar cal= sim.getCalendar();
       cal.add(cal.DAY_OF_MONTH, 30);
       String expecteddate=sim.format(cal.getTime());
		return expecteddate;
	
		
	}

	
}
