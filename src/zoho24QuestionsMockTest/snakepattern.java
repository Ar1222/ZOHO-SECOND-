package zoho24QuestionsMockTest;

public class snakepattern {

	public static void main(String[] args) {
		int mat[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int n=3;
		snake(mat,n);

	}

	private static void snake(int[][] mat,int n) {
		
		int num=mat.length;
		for(int i=0;i<num;i++) {
			if(i%2==0) {
				for(int j=0;j<n;j++) {
					System.out.print(mat[i][j]);
				}
			}else {
				for(int j=n-1;j>=0;j--) {
					System.out.print(mat[i][j]);
				}
			}
			System.out.println();
		}
		
	}

}
