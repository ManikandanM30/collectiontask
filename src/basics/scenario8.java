package basics;
import java.util.ArrayList;
import java.util.List;

public class scenario8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]rec= {1,2,4,7,8,10};
		List<Integer>miss=new ArrayList<>();
		for(int i=1;i<rec.length;i++) {
			for(int j=rec[i-1]+1;j<rec[i];j++) {
				miss.add(j);
			}
		}
		System.out.println("Missing packet id: "+miss);

	}

}
