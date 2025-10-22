package zoho12Questions;

public class uniqueElement {

	public static void main(String[] args) {
		int arr[]= {2,2,3,4,4};
		System.out.println(unique(arr));

	}

	private static int unique(int[] arr) {
		int result=0;
		for(int num:arr) {
			result^=num;
		}
		return result;
	}

}
