package ONLY_Package;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

public class Last_non_repeated_char {

	public static void main(String[] args) {


		StringBuffer str1=new StringBuffer("Samserra");
		
		StringBuffer str=str1.reverse();
		Map<Character,Integer> map=new HashMap<>();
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
				return;   
			}
		}
			for(Character c:map.keySet()) {
				 if(map.get(c)>1) {
					 str.replace(str.indexOf(c.toString()), 1, "");
					
				}
			}
			System.out.println(str);

	}
}

