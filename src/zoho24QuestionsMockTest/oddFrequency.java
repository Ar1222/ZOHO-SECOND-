package zoho24QuestionsMockTest;

public class oddFrequency {

	public static void main(String[] args) {
		String str="abbcd";
		System.out.println(odd(str));
	}

	private static String odd(String str) {
		
		int count[]=new int[256];
		for(char c: str.toCharArray()) {
			count[c]++;
		}
		StringBuilder sb=new StringBuilder();
		
		for(char c:str.toCharArray()) {
			if(count[c]%2==1) {
				sb.append(c);
				count[c]++;
			}
		}
		return sb.toString();
	}

}
