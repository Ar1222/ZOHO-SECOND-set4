package RecentQuestions;

import java.util.Arrays;

public class oddEvenSort {

	public static void main(String[] args) {
		int arr[]= {2,1,4,3,7,9,8,6};
		oddEvenSort(arr);
		System.out.println(Arrays.toString(arr));
		}

	private static void oddEvenSort(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				
				if(arr[i]%2!=0 &&arr[j]%2!=0) {
					if(arr[i]>arr[j]) {
						swap(arr,i,j);
					}
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				
				if(arr[i]%2==0 &&arr[j]%2==0) {
					if(arr[i]<arr[j]) {
						swap(arr,i,j);
					}
				}
			}
		}
		
	}

	private static void swap(int[] arr, int i, int j) {
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
		
	}

}
