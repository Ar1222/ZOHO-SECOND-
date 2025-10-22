package zoho12Questions;

public class binaryaddition {

	public static void main(String[] args) {
		String s1="10110";
		String s2="11011";
		
		String result="";
		int i=s1.length()-1;
		int j=s2.length()-1;
		int carry=1;
		
		while(i>=0 || j>=0 || carry==1 ) {
			int digit1=(i>=0)?s1.charAt(i) - '0':0;
			int digit2=(j>=0)?s2.charAt(j) - '0':0;
			int sum=digit1+digit2+carry;
			result=(sum%2)+result;
			carry=sum/2;
			i--;
			j--;
			
		}
		System.out.println(result);

	}

}
