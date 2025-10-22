package zoho24QuestionsMockTest;

public class unmatched {

	public static void main(String[] args) {
		String str1="archana";
		String str2="arciana";
		matched(str1,str2);

	}

	private static void matched(String str1, String str2) {
		
		StringBuilder sb1=new StringBuilder();
		StringBuilder sb2=new StringBuilder();
		boolean inMatch=false;
		
		for(int i=0;i<str1.length();i++) {
			if(str1.charAt(i)!=str2.charAt(i)) {
				sb1.append(str1.charAt(i));
				sb2.append(str2.charAt(i));
				inMatch=true;
			}else if(inMatch) {
				System.out.println(sb1 +" "+sb2);
				sb1.setLength(0);
				sb2.setLength(0);
				inMatch=false;
			}
		}
		if(inMatch) {
			System.out.println(sb1 +" "+sb2);
		}
		
	
	}

}
