package basics;

public class scenarioo10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]with= {12000,60000,45000,51000,200000};
		System.out.println("Indices of suspecious transaction: ");
		for(int i=1;i<with.length;i++) {
			if(with[i]>50000) {
				System.out.println(i);
			}
		}

	}

}
