package zoho12QuestionsMockTest;

public class longestSubstring {

	public static void main(String[] args) {
		String str="abcab";
		System.out.println(longest(str));

	}

	private static int longest(String str) {
		int start=0;
		int maxLen=0;
		
		int lastSeen[]=new int[256];
		
		for(int i=0;i<str.length();i++) {
			char curChar=str.charAt(i);
			if(lastSeen[curChar]>start) {
				start=lastSeen[curChar];
			}
			lastSeen[curChar]=i+1;
			maxLen=Math.max(maxLen, i+1-start);
		}
		return maxLen;
	}

}
