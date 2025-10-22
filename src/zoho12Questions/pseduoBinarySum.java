package zoho12Questions;

public class pseduoBinarySum {

	public static void main(String[] args) {
		int num=51;
		System.out.println(pseudo(num));
	}

	private static int pseudo(int num) {
		int max=0;
		for(int i=0;i<num;i++) {
			int digit=num%10;
			max=Math.max(max, digit);
			num=num/10;
		}
		return max;
	}

}
