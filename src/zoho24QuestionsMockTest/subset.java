package zoho24QuestionsMockTest;

public class subset {

	public static void main(String[] args) {
		String str1="test123string";
		String str2="123";
		System.out.println(subset(str1,str2));
	}

	private static int subset(String str1, String str2) {
		int n=str1.length(),m=str2.length();
		
		  int j=0,start=-1;
		  for(int i=0;i<n;i++) {
			if(j<m && str1.charAt(i)==str2.charAt(j)) {
				if(j==0) {
					start=i;
				}
				j++;
			}
		}
	
		return (j==m)?start:-1;
	}

}
