package zoho12QuestionsMockTest;

public class Equilibrium {

	public static void main(String[] args) {
		int arr[]= {3,4,5,4,3};
		System.out.println(equi(arr));

	}

	private static int equi(int[] arr) {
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
