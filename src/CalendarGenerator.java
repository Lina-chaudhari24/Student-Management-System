import java.util.Calendar;
import java.util.Scanner;

public class CalendarGenerator {

	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter year: ");
		int year = sc.nextInt();
		
		System.out.print("Enter month: ");
		int month = sc.nextInt();
		
		printCalendar(year, month);
		sc.close();
	}
	
	public static void printCalendar(int year, int month)
	{
		Calendar cal = Calendar.getInstance();
		cal.set(year, month-1, 1); //month 0-11 hota hai java main
		
		int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK); //1=Sunday,7=Saturday
		int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
		
		System.out.println("Mon  Tue  Wed  Thu  Fri  Sat  Sun");
		
		int startDay = firstDayOfWeek -2;
		if(startDay < 0)startDay = 6;
		
		for(int i=0; i<startDay;  i++) {
			System.out.print("     ");//4 space
		}
		for(int day =1; day<= daysInMonth;day++) {
			System.out.printf("%-4d ", day);
			
			if((day + startDay)% 7 == 0) {
				System.out.println();
			}
		}
		System.out.println( );
	}
}

