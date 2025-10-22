package zoho24QuestionsMockTest;

public class maxConsecutive {

	public static void main(String[] args) {
		int arr[]= {2,3,3,3,3,1,1,1,1,1};
		int result=max(arr);
		if(result>1) {
			System.out.println(result);
		}

	}

	private static int max(int[] arr) {
		
		if(arr.length==0) {
			System.out.println("No subarraysFound");
		}
		int maxCount=1,curCount=1;
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]==arr[i-1]) {
				curCount++;
				if(maxCount<curCount) maxCount=curCount;
			}else {
				curCount=1;
			}
		}
				
		return maxCount;
	}

}
