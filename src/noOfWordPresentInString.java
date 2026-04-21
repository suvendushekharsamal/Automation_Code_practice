import java.util.HashMap;
import java.util.Map;

public class noOfWordPresentInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="i am am learning learning learning java java programming";
		String word[]=str.trim().split("\\s+");
		for(String st: word) {
			System.out.println(st);
		}
		Map<String, Integer> map= new HashMap<>();
		for(String wd: word) {
			if(map.get(wd)==null) {
				map.put(wd, 1);
			}
			else if(map.get(wd)>=1) {
				map.put(wd, map.get(wd)+1);
			}
		}
		System.out.println(map);

	}

}
