package zoho24QuestionsMockTest;

public class EquilibriumIndex {

	public static void main(String[] args) {
		int arr[]= {4,4,5,4,4};
		System.out.println(index(arr));

	}

	private static int index(int[] arr) {
		int total=0;
		for(int num:arr) {
			total+=num;
		}
		int leftSum=0;
		
		for(int i=0;i<arr.length;i++) {
			total-=arr[i];
			
			if(total==leftSum) {
				return i;
			}else {
				leftSum+=arr[i];
			}
		}
		return -1;
	}

}
