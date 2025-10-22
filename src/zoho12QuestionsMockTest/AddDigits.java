package zoho12QuestionsMockTest;

public class AddDigits {

	public static void main(String[] args) {
		int num=721;
		System.out.println(add(num));
	}

	private static int add(int num) {
		if(num==0) return 0;
		if(num%9==0) return 9;
		return num%9;
	}

}
