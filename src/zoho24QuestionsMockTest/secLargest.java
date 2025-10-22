package zoho24QuestionsMockTest;

public class secLargest {

	public static void main(String[] args) {
		int arr[]= {3,4,5,6,7};
		System.out.println(sec(arr));
	}

	private static int sec(int[] arr) {
		int max=Integer.MIN_VALUE;
		int secMax=Integer.MIN_VALUE;
		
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
