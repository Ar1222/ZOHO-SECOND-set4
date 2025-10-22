package RecentQuestions;

public class SortLikeWaveForm {

	public static void main(String[] args) {
		int arr[]= {20,10,8,4,2};
		
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		for(int i=0;i<arr.length-1;i+=2) {
			
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			
		}
		for(int n:arr) {
			System.out.print(n+" ");
		}

	}

}
