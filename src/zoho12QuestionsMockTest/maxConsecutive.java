package zoho12QuestionsMockTest;

public class maxConsecutive {

	public static void main(String[] args) {
		int arr[]= {2,3,1,1,1,3,4,4,4,4,4};
		int result=maxConsecutive(arr);
		if(result>1) {
			System.out.println(result);
		}

	}

	private static int maxConsecutive(int[] arr) {
		 if(arr.length==0) {
			 System.out.println("No subarrays found..");
			 return 0;
		 }
		 
		int  maxCount=1,curCount=1;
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
