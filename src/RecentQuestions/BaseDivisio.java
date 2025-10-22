package RecentQuestions;

public class BaseDivisio {

	public static void main(String[] args) {
		int num=13,base=3;
		String sum="";
		while(num>0) {
			sum+=num%base;
			num=num/base;
		}
		System.out.println(sum);
	}

}
