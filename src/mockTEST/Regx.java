package mockTEST;

public class Regx {

	public static void main(String[] args) {

		String txt="abcbbcabb";
		  String patrn="cb*cab+";
		System.out.println(regex(txt,patrn));

	}

	private static String  regex(String txt, String patrn) {
		for(int i=0;i<txt.length()-1;i++) {
			int t=i,p=0;
			while(p<patrn.length()) {
				if(p+1<patrn.length() && (patrn.charAt(p+1)=='*' || patrn.charAt(p+1)=='+')) {
					char ch=patrn.charAt(p);
					boolean isPlus=patrn.charAt(p+1)=='+';
					
					int count=0;
					while(t<txt.length() && txt.charAt(t)==ch) {
						t++;
						count++;
					}
					if(isPlus && count ==0) {
						break;
					}
					p+=2;
				}else {
					if(t>=txt.length() || txt.charAt(t)!=patrn.charAt(p)) {
						break;
					}
					t++;
					p++;
				}
			}
			if(p==patrn.length()) {
				return txt.substring(i, t);
			}
		}
		return "";
	}

}
