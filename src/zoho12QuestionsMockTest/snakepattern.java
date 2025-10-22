package zoho12QuestionsMockTest;

public class snakepattern {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int n=3;
		snake(arr,n);
	}

	private static void snake(int[][] arr, int n) {
		int num=arr.length;
		for(int i=0;i<num;i++) {
			if(i%2==0) {
				for(int j=0;j<n;j++) {
					System.out.print(arr[i][j]);
				}
			}else {
				for(int j=n-1;j>=0;j--) {
					System.out.print(arr[i][j]);
				}
			}
			System.out.println();
		}
		
	}

}
