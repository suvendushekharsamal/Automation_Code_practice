package ONLY_Package;

import java.util.HashMap;
import java.util.Map;

public class highest_occured_char {

	public static void main(String[] args) {

		String str="hhafsvvevstush";
		Map<Character,Integer> map = new HashMap<>();
		
		for(int i=0;i<str.length();i++) {
			if(map.get(str.charAt(i))==null){
				map.put(str.charAt(i), 1);
			}
			else {
				map.put(str.charAt(i), map.get(str.charAt(i))+1);
			}
		}
		int max=0;
		String st="";
		for(Character c: map.keySet()) {
			if(map.get(c)>max) {
				st=c.toString();
				max=map.get(c);
			}
		}
System.out.println(st);
	} 

}
