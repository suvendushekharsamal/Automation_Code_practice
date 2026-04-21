import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Count_No_without_inBuilt_func {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {1,1,2,2,2,3,3,4,4,4};
		Set<Integer> set=new TreeSet<>();
		for(int i=0;i<arr.length;i++) {
		set.add(arr[i]);
		}
		List<Integer> list=new ArrayList<>();
		
		
		for(int i : set) {
			System.out.println("Set data id "+i);
		int count=0;
			for(int j=0;j<arr.length;j++) {
				if(i==arr[j]) {
					count++;
				}
		}
			System.out.println(i+" :"+count);
		}
	}

}
