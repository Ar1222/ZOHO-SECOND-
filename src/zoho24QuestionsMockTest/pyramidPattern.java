package zoho24QuestionsMockTest;

public class pyramidPattern {

	public static void main(String[] args) {
		int num=5;
		for(int i=1;i<=num;i++) {
			for(int space=1;space<=num-i;space++) {
				System.out.print(" ");
			}
			int n=i;
			for(int j=1;j<=i;j++) {
				System.out.print(n++);
			}
			n-=2;
			for(int j=1;j<i;j++) {
				System.out.print(n--);
			}
			System.out.println();
		}

	}

}
