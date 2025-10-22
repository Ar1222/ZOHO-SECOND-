package zoho24QuestionsMockTest;

public class largestarrayofnum {

	public static void main(String[] args) {
		int arr[]= {5,4,6,7,8,9};
		
		int count[]=new int[20];
		
		for(int num:arr) {
			count[num]++;
		}
        StringBuilder sb=new StringBuilder();
		for(int i=9;i>=0;i--) {
			if(count[i]>0) {
				sb.append(i+" ");
				count[i]--;
			}
		}
		System.out.println(sb);
	}

}
