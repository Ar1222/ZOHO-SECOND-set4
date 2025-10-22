package RecentQuestions;

public class NearNumber {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		int k=6;
		int lb=0;
		int ub=arr.length-1;
		while(lb<=ub) {
			int mid=(lb+ub)/2;
			if(arr[mid]==k) {
				lb=mid+1;
				ub=mid-1;
				break;
			}else if(arr[mid]<k) {
				lb=mid+1;
			}else {
				ub=mid-1;
			}
		}
		if(lb>=arr.length) {
			System.out.println(arr[ub]);
		}else if(ub<0) {
			System.out.println(arr[lb]);
		}else {
			if(Math.abs(arr[lb]-k)<Math.abs(arr[ub]-k)) {
				System.out.println(arr[lb]);
			}else {
				System.out.println(arr[ub]);
			}
		}
	
	}
}
