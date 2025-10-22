package zoho24QuestionsMockTest;

public class spiralMatrix {

	public static void main(String[] args) {
		int n=3;
		int mat[][]=new int[n][n];
		int value=1;
		int right=n-1,left=0,top=0,bottom=n-1;
		while(left<=right && top<=bottom) {
			for(int i=left;i<=right;i++) {
				mat[top][i]=value++;
			}
			top++;
			for(int i=top;i<=bottom;i++) {
				mat[i][right]=value++;
			}
			right--;
		if(left<=right) {
			for(int i=right;i>=left;i--) {
				mat[bottom][i]=value++;
			}
			bottom--;
		}
		
		if(top<=bottom) {
			for(int i=bottom;i>=top;i--) {
				mat[i][left]=value++;
			}
			left++;
		}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.printf("%3d", mat[i][j]);
			}
			System.out.println();
		}

	}

}
