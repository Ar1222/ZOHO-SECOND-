package zoho24QuestionsMockTest;

public class binaryAddition {

	public static void main(String[] args) {
		String str="1011";
		String str1="0111";
		String result=" ";
		int i=str.length()-1;
		int j=str1.length()-1;
		int carry=1;
		
		while(i>=0 || j>=0 || carry==1) {
			int digit1=(i>=0)?str.charAt(i) -'0':0;
			int digit2=(j>=0)?str.charAt(j) -'0':0;
			int sum=digit1+digit2+carry;
			result=(sum%2)+result;
			carry=sum/2;
			i--;
			j--;
			
		}
		System.out.println(result);
		

	}

}
