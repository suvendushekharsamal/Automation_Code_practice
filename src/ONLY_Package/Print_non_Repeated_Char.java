package ONLY_Package;

import java.util.HashMap;
import java.util.Map;

public class Print_non_Repeated_Char {

	public static void main(String[] args) {
		String str="ISITanbulak";
	Map<Character,Integer> rep= new HashMap();
		//program for reverse the word
		for(int i=0;i<str.length();i++) {
			if(rep.get(str.charAt(i))!=null) {
				rep.put(str.charAt(i), rep.get(str.charAt(i))+1);
				
				}
			else {
				rep.put(str.charAt(i),1);
			}
		}
		for(int i=0;i<str.length();i++) {
			
	            if(rep.get(str.charAt(i))==1) {
				System.out.println(str.charAt(i));
	            return;
	            }
			
		}
	
	}
}
