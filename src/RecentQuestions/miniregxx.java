package RecentQuestions;

public class miniregxx {

	public static void main(String[] args) {
	  String txt="abcbbcabb";
	  String pattern="cb*cab+";
	  System.out.println(find(txt,pattern));

	}

	private static String find(String txt, String pattern) {
		for(int i=0;i<=txt.length()-1;i++) {
			int t=i,p=0;
			while(p<pattern.length()) {
				if(p+1<pattern.length() && (pattern.charAt(p+1)=='*' ||pattern.charAt(p+1)=='+')) {
					char ch=pattern.charAt(p);
					boolean isPlus=pattern.charAt(p+1)=='+';
					
					int count=0;
					while(t<txt.length() && txt.charAt(t)==ch) {
						t++;
						count++;
					}
					if(isPlus && count==0) break;
					p+=2;
				}else {
					if(t>=txt.length() || txt.charAt(t)!=pattern.charAt(p)) {
						break;
					}
					t++;
					p++;
				}
			}
			if(p==pattern.length()) {
				return txt.substring(i, t);
			}
		}
		return "";
	}

}
