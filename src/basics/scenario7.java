package basics;

public class scenario7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double[]sal= {30000,40000,25000,50000,45000};
		int[]perf= {9,6,7,4,8};
		for(int i=0;i<sal.length;i++) {
			double hike=0;
			if(perf[i]>=9) {
				hike=0.40;
			}else if(perf[i]>=7) {
				hike=0.25;
			}else if(perf[i]>=5) {
				hike=0.10;
			}
			sal[i]=sal[i]+sal[i]*hike;
			System.out.println("Employee "+(i+1)+" performance= "+perf[i]+" new salary= "+sal[i]);
		}

	}

}
