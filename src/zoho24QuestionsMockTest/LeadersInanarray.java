package zoho24QuestionsMockTest;

public class LeadersInanarray {

	public static void main(String[] args) {
		int arr[]= {3,7,4,5,2};
		StringBuilder sb=new StringBuilder();
		int curLeader=arr[arr.length-1];
		sb.append(curLeader);
		
		for(int i=arr.length-2;i>0;i--) {
			if(arr[i]>curLeader) {
				curLeader=arr[i];
				sb.insert(0, curLeader +" ");
			}
		}
		
		System.out.println(sb);
	}

}
