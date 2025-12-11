package basics;

public class scenario3 {

	public static void main(String[] args) {
		
		int exp[]= {10,20,30,40};
		int act[]= {10,18,35,38};
		System.out.println("Mismatched Boxes:");
		for(int i=0;i<exp.length;i++) {
			if(exp[i]!=act[i]) {
				int diff=act[i]-exp[i];
				System.out.println("Box"+(i+1)+":Expected= "+exp[i]+", Actual= "+act[i]+", Difference= "+diff);
			}
		}

	}

}
