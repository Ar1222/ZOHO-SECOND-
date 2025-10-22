package zoho24QuestionsMockTest;

public class dateManipulation {

	public static void main(String[] args) {
		int day=5;
		int month=5;
		int year=2026;
		int n=10;
		
		int daysInMonth[]= {31,30,31,30,31,30,31,30,31,31,30,31};
		while(n>0) {
			if(IsLeapYear(year)) {
				daysInMonth[1]=29;
			}else {
				daysInMonth[1]=28;
			}
			
			int daysLeftInMonth=daysInMonth[month-1]-day;
			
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
		String d=(day<10)?"0"+day:""+day;
		String m=(month<10)?"0"+month:""+month;
		System.out.println(d+"-"+m+"-"+year);

	}

	private static boolean IsLeapYear(int year) {
		// TODO Auto-generated method stub
		return (year%400==0 || year%4==0 || year%100!=0);
	}

}
