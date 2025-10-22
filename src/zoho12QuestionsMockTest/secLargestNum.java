package zoho12QuestionsMockTest;

public class secLargestNum {

	public static void main(String[] args) {
		int arr[]= {3,4,5,2,6};
		System.out.println(second(arr));

	}

	private static int second(int[] arr) {
		int max=Integer.MIN_VALUE;
		int secMax=Integer.MAX_VALUE;
		
		for(int num:arr) {
			if(max<num) {
				secMax=max;
				max=num;
			}else if(secMax<num && num!=max) {
				secMax=num;
			}
		}
		if(secMax==Integer.MIN_VALUE) {
			return max;
		}
		return secMax;
	}

}
