package basics;

public class scenario2 {

	public static void main(String[] args) {
		
		int mrk[]= {75,83,86,78,95,89,92};
		int fst=Integer.MIN_VALUE;
		int scnd=Integer.MIN_VALUE;
		int trd=Integer.MIN_VALUE;
		for(int i:mrk) {
			if(i>fst) {
				trd=scnd;
				scnd=fst;
				fst=i;
			}else if(i>scnd) {
				trd=scnd;
				scnd=i;
			}else if(i>trd) {
				trd=i;
			}
		}
		System.out.println("1st= "+fst);
		System.out.println("2nd= "+scnd);
		System.out.println("3rd= "+trd);

	}

}
