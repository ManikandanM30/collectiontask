package basics;

public class scenario5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int amt=3700;
		int notes[]= {2000,500,200,100};
		System.out.println("Dispensing notes");
		for(int i:notes) {
			if(amt>=i) {
				int count=amt/i;
				amt=amt%i;
				System.out.println(i+" x "+count);
			}
		}

	}

}
