package basics;
import java.util.LinkedHashSet;
public class scenario4 {

	public static void main(String[] args) {
		int vis[]= {101,102,103,101,104,102,105};
		LinkedHashSet<Integer>unique=new LinkedHashSet<>();
		for (int v:vis) {
			unique.add(v);
			
		}
		System.out.println("Unique visitors");
		for(int id:unique) {
			System.out.println(id+" ");
		}

	}

}
