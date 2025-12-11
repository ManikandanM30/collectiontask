package basics;

public class scenario9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]steps= {3000,6000,7000,2000,5200,5400,5500,4000};
		int l=0,c=0,strt=-1,cstrt=0;
		for(int i=0;i<steps.length;i++) {
			if(steps[i]>5000) {
				if(c==0) {
					cstrt=i;
				}c++;
				if(c>l) {
					l=c;
					strt=cstrt;
				}
			}else {
				c=0;
			}
		}
		System.out.println("Longest streak length = "+l);
		System.out.println("Start at index = "+strt);

	}

}
