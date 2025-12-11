package task;
import java.util.*;
class applicant{
	int id;
	String name;
	double exp;
	applicant(int id,String name,double exp){
		this.id=id;
		this.name=name;
		this.exp=exp;
	}
}
public class task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		ArrayList<applicant>shortlisted=new ArrayList<>();
		ArrayList<applicant>rejected=new ArrayList<>();
		System.out.println("Enter no of applicants: ");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("Enter the applicant details: "+(i+1));
			System.out.println("Enter Applicant ID: ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Applicant Name: ");
			String name=sc.nextLine();
			System.out.println("Enter Years of experience: ");
			double exp=sc.nextDouble();
			
			applicant a=new applicant(id,name,exp);
			if(exp>=2) {
				shortlisted.add(a);
			}else {
				rejected.add(a);
			}
			
			
			
		}
		System.out.println("\n====== Shortlisted List ======");
		for(applicant a:shortlisted) {
			System.out.println("Applicant ID: "+a.id+" | Applicant Name: "+a.name+" | Experience: "+a.exp);
		}
		System.out.println("\n====== Rejected List ======");
		for(applicant a:rejected) {
			System.out.println("Applicant ID: "+a.id+" | Applicant Name: "+a.name+" | Experience: "+a.exp);
		}
		sc.close();
	}

}
