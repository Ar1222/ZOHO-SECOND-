package zoho24QuestionsMockTest;

public class largestsubstring {

	public static void main(String[] args) {
		String str="ababc";
		System.out.println(sub(str));
	}

	private static int sub(String str) {
		int start=0;
		int maxLen=0;
		int lastSeen[]=new int[256];
		for(int i=0;i<str.length();i++) {
			lastSeen[i]++;
		}
		
		for(int i=0;i<str.length();i++) {
			char curChar=str.charAt(i);
			if(lastSeen[curChar]>start) {
				start=lastSeen[curChar];
			}
			lastSeen[curChar]=i+1;
			maxLen=Math.max(maxLen, i+1 -start);
		}
		return maxLen;
	}

}
