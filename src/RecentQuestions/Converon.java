package RecentQuestions;

public class Converon {
	public static void main(String[] args) {
		String v1="0.1",v2="1.1";
		System.out.println(compare(v1,v2));
		
		
	}

	private static int compare(String v1, String v2) {
		String[] p1=v1.split("\\.");
		String[] p2=v2.split("\\.");
		int n=Math.max(p1.length, p2.length);
		for(int i=0;i<n;i++) {
			int num1=i<p1.length?removeLeadingZero(p1[i]):0;
			int num2=i<p2.length?removeLeadingZero(p2[i]):0;
			
			if(num1> num2) return 1;
			if(num1< num2) return -1;
		}
		return 0;
	}

	private static int removeLeadingZero(String s) {
		int i=0;
		while(i<s.length() && s.charAt(i)=='0') {
			i++;
		}
		return i==s.length()?0:Integer.parseInt(s.substring(i));
	}
}
