package RecentQuestions;

public class dates {
	static int[] daysInMonth= {31,28,31,30,31,30,31,31,30,31,30,31};
	public static void main(String[] args) {
		int d1=25,m1=8,y1=2025;
		int d2=21,m2=2,y2=2025;
		
		int dayDiff=d2-d1;
		int monDiff=m2-m1;
		int yearDiff=y2-y1;
		
		if(dayDiff<0) {
			m2--;
			if(m2==0) {
				m2=12;
				y2--;
			}
			 dayDiff+=(m2==2 && isLeaf(y2))?29:daysInMonth[m2-1];
			 monDiff--;
		}
		if(monDiff<0) {
			monDiff+=12;
			yearDiff--;
		}
		System.out.println("dayDiff "+dayDiff+" monDiff "+monDiff+" yearDiff "+yearDiff);

	}
	private static boolean isLeaf(int y) {
		
		return (y%400==0 ||( y%4==0 && y%100!=0));
	}

}
