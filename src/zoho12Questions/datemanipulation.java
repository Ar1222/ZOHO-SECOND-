package zoho12Questions;

public class datemanipulation {

	public static void main(String[] args) {
		int day=4;
		int month=3;
		int year=2024;
		int n=5;
		
		int daysInMonth[]= {31,30,31,30,31,30,31,31,30,31,30,31};
		
		while(n>0) {
			if(IsLeapYear(year)) {
				daysInMonth[1]=29;
			}else {
				daysInMonth[1]=28;
			}
			
			int daysLeftInMonth=daysInMonth[month-1] -day;
			
			if(n<=daysLeftInMonth) {
				day+=n;
				n=0;
			}else {
				n-=daysLeftInMonth +1;
				day=1;
				month++;
				if(month>12) {
					month=1;
					year++;
				}
			}
		}
		String d=(day<10)?"0"+day :" "+day;
		String m=(month<10)?"0"+month :" "+month;
		System.out.println(d+"-"+m+"-"+year);
		
		
	}

	private static boolean IsLeapYear(int year) {
		return year%4==0 || year%400==0 || year%100!=0;
	}

}
