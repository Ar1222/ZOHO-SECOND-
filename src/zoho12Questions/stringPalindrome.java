package zoho12Questions;

public class stringPalindrome {

	public static void main(String[] args) {
		String str="abbA";
		System.out.println(isPalindrome(str));
	}

	private static boolean isPalindrome(String str) {
		int left=0;
		int right=str.length()-1;
		while(left<right) {
		if(!Character.isAlphabetic(str.charAt(left))) {
			left++;
		}else if(!Character.isAlphabetic(str.charAt(right))) {
			right--;
		}else if(str.charAt(left)!=str.charAt(right)) {
			return false;
		}else {
			left++;
			right--;
		}
	}
		return true;
	}

}
