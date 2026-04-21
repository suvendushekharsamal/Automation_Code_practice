import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatedChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String str="AABBCDDE";
		Map<Character,Integer> map= new HashMap<>();
		for(int i=0;i<str.length();i++) {
		if(map.get(str.charAt(i))==null) {
			map.put(str.charAt(i), 1);
		}
		else {
		map.put(str.charAt(i), map.get(str.charAt(i))+1);
		}

		}
		System.out.println(map);
		for(int i=0;i<str.length();i++) {
		
		if(map.get(str.charAt(i))==1) {
			System.out.println(str.charAt(i));
			break;
		}
		
		}
		for( int i=0;i<str.length();i++) {
			int count=0;
			for(int j=i+1;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
				}
				
			}
			if(count<=0)
				System.out.println(str.charAt(i));
				break;
		}
		
	}

}
