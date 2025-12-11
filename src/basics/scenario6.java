package basics;

public class scenario6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []oxy= {95,88,92,70,90,85};
		System.out.println("Critical patient indices:");
		for(int i=0;i<oxy.length;i++) {
			if(oxy[i]<90) {
				System.out.println(i);
			}
		}

	}

}
