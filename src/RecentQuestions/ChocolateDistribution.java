package RecentQuestions;

public class ChocolateDistribution {

	public static void main(String[] args) {
		int arr[]= {1,4,7,2,3,4};
		int m=3;
		System.out.println(chocolate(arr,m));

	}

	private static int chocolate(int[] arr, int m) {
		if(m==0 || arr.length==0) {
			return 0;
		}
		if(m>arr.length) {
			return -1;
		}
		int minDif=Integer.MAX_VALUE;
		for(int i=0;i+m-1<arr.length;i++) {
			int dif=Math.abs(arr[i]-arr[i+m-1]);
			minDif=Math.min(minDif, dif);
		}
		return minDif;
	}

}
