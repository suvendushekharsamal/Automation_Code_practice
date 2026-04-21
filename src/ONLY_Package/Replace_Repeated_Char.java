package ONLY_Package;

import java.util.HashMap;
import java.util.Map;

public class Replace_Repeated_Char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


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
		 
			for(Character c:map.keySet()) {
				 if(map.get(c)>1) {
					 str.replace(str.indexOf(c.toString()), 1, "");
					
				}
			}
			System.out.println(str);
}}