package task;
import java.util.*;
class bank{
	int cid;
	String cname;
	double sal;
	bank(int cid,String cname,double sal){
		this.cid=cid;
		this.cname=cname;
		this.sal=sal;
	}
}
public class task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		ArrayList<bank>eligible=new ArrayList<>();
		ArrayList<bank>noteligible=new ArrayList<>();
		System.out.println("Enter the no of customers: ");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("Enter the details of customer "+(i+1));
			System.out.println("\n");
			System.out.println("Enter Customer ID: ");
			int cid=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Customer Name: ");
			String cname=sc.nextLine();
			System.out.println("Monthly Salary: ");
			double sal=sc.nextDouble();
			
			bank b=new bank(cid,cname,sal);
			if(sal>=25000) {
				eligible.add(b);
			}else {
				noteligible.add(b);
			}
			
			
			
		}
		System.out.println("\n====== Eligible Cutomers List for Loan ======");
		for(bank b:eligible) {
			System.out.println("Applicant ID: "+b.cid+" | Applicant Name: "+b.cname+" | Experience: "+b.sal);
		}
		System.out.println("\n====== Not Eligible Customers List for Loan ======");
		for(bank b:noteligible) {
			System.out.println("Applicant ID: "+b.cid+" | Applicant Name: "+b.cname+" | Experience: "+b.sal);
		}
		sc.close();

	}

}
