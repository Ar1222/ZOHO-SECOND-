package zoho12Questions;

public class nonrepeatingchar {

	public static void main(String[] args) {
          String str="abb";
          System.out.println(nonrepeating(str));

	}

	private static Character nonrepeating(String str) {
		int n=str.length();
		if(n<=1) {
			return null;
		}
		
		int count[]=new int[256];
		for(int i=0;i<n;i++) {
			count[str.charAt(i)]++;
		}
		
		for(int i=0;i<n;i++) {
			if(count[str.charAt(i)]==1) {
				return str.charAt(i);
			}
		}
		return null;
	}

}
