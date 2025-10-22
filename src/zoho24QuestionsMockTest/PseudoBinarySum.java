package zoho24QuestionsMockTest;

public class PseudoBinarySum {

	public static void main(String[] args) {
		int num=51;
		System.out.println(binary(num));
	}

	private static int binary(int num) {
         int max=0;
         while(num>0) {
        	 int digit=num%10;
        	 max=Math.max(max, digit);
        	 num/=10;
         }
        return max;
	}

}
