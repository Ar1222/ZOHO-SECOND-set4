package RecentQuestions;

public class summary {
	public static void main(String[] args) {
		 int arr[]= {1,1,2,3,4};
		 int max=arr[0];
		 for(int i=1;i<arr.length;i++) {
			 if(arr[i]>max) {
				 max=arr[i];
			 }
		 }
		 int freq[]=new int[max+1];
		 for(int i=0;i<arr.length;i++) {
			 freq[arr[i]]++;
		 }
		 int maxFreq=0;
		 for(int f:freq) {
			if(f>maxFreq)maxFreq=f;
		 }
		 
		 int []sum=new int[maxFreq+1];
		 for(int i=0;i<=max;i++) {
			 if(freq[i]>0) {
				 sum[freq[i]]+=i;
			 }
		 }
		 for(int i=1;i<=maxFreq;i++) {
			 if(sum[i]>0) {
				 System.out.println(i+"->"+sum[i]);
			 }
		 }
		 
	}

}
