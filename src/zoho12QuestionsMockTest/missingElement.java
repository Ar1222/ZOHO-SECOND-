package zoho12QuestionsMockTest;

public class missingElement {

	public static void main(String[] args) {
		int arr[]= {3,2,1};
		System.out.println(missing(arr));
	}

	private static int missing(int[] arr) {
		int n=arr.length;
		int total=n*(n+1)/2;
		
		for(int num:arr) {
			total-=num;
		}
		return total;
	}

}
