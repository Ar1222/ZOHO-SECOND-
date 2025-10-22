package zoho12Questions;

public class spiralmatrix {

	public static void main(String[] args) {
		int mat[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int n=mat.length;
		int value=1;
		int top=0,bottom=n-1,left=0,right=n-1;
		
		while(top<=bottom && left<=right) {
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
				System.out.printf("%3d",mat[i][j]);
			}
			System.out.println();
		}

	}

}
