package zoho12QuestionsMockTest;

public class largestnoofarray {

	public static void main(String[] args) {
		int arr[]= {8,9,2,3,10};
		int count[]=new int[20];
		for(int num:arr) {
			count[num]++;
		}
		StringBuilder sb=new StringBuilder();
		for(int i=10;i>0;i--) {
			if(count[i]>0) {
				sb.append(i+" ");
				count[i]--;
			}
		}
      System.out.println(sb);
	}

}
