package zoho12QuestionsMockTest;

public class numpattern44 {

	public static void main(String[] args) {
		int n=7;
		int center=n/2;
		
		for(int i=0;i<n;i++) {
			int rowDis=(i<=center)?i:n-i-1;
			for(int j=0;j<n;j++) {
				int colDis=(j<=center)?j:n-j-1;
				
				int layers=Math.min(rowDis, colDis);
				System.out.print(center+1-layers);
			}
			System.out.println();
		}
	}

}
