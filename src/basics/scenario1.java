package basics;
public class scenario1 {
	public static void main(String[]args){
		
		int readings[]= {30,31,33,35,70,37,39,98,40};
		System.out.println("Original readings: ");
		printarr(readings);
		for(int i=1;i<readings.length -1;i++) {
			if(readings[i]>readings[i-1]+20) {
				readings[i]=(readings[i-1]+readings[i+1])/2;
			}
		}
		System.out.println("Corrected readings: ");
		printarr(readings);
	}
		private static void printarr(int arr[]){
			for(int i: arr) {
				System.out.print(i+" ");
			}
		System.out.println();
	
		}
	}
