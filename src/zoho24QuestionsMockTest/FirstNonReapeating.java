package zoho24QuestionsMockTest;

public class FirstNonReapeating {

	public static void main(String[] args) {
		String str="bcddce";
		System.out.println(non(str));
	}

	private static Character non(String str) {
	     int n=str.length();
	     if(n<=0) {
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
