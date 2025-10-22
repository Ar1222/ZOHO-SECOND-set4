package RecentQuestions;
import java.util.*;
public class ReoveDuplicatesString {

	public static void main(String[] args) {
		String str="aa1bc1d";
		char[] arr=str.toCharArray();
		int n=arr.length;
		boolean[]seeAlpa=new boolean[52];
		int[]lastPosDigit=new int[10];
		for (int i=0;i<n;i++) {
			if(arr[i]>='0' &&arr[i]<='9') {
				lastPosDigit[arr[i]-'0']=i;
			}
		}
		int writeIndex=0;
		for(int i=0;i<n;i++) {
			char ch=arr[i];
			if(ch>='a' && ch<='z') {
				int index=ch-'a';
				if(!seeAlpa[index]) {
					seeAlpa[index]=true;
					arr[writeIndex++]=ch;
				}
			}else if(ch>='A' && ch<='Z') {
				int index=26+(ch-'A');
				if(!seeAlpa[index]) {
					seeAlpa[index]=true;
					arr[writeIndex++]=ch;
				}
			}else if(ch>='0' &&ch<='9') {
				if(i==lastPosDigit[ch-'0']) {
					arr[writeIndex++]=ch;
				}
			}
		}
		System.out.println(new String (arr,0,writeIndex));
	}

}



















