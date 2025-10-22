package zoho24QuestionsMockTest;

public class uniqueElement {

	public static void main(String[] args) {
		int arr[]= {3,3,4,5,5};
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
