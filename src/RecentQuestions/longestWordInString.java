package RecentQuestions;

public class longestWordInString {

	public static void main(String[] args) {
		String str="ILove ZohoCompany";
		String longest="";
		String s[]=str.split(" ");
		for(String w:s) {
			if(w.length()>longest.length()) {
				longest=w;
			}
		}
		System.out.println(longest);
	}

}
