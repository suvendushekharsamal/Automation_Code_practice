import java.util.HashMap;
import java.util.Map;

public class ANAGRAMString {

	public static void main(String args[]){
		
//		boolean val=false;
//		boolean val1=false;
//		String str = "stoop";
//		String str1 = "posto";
//		if(str.length()==str1.length()) {
//			for(int i=0;i<str1.length(); i++) {
//				if(str.contains(String.valueOf(str1.charAt(i)))) {
//					val1=true;
//				}
//				else {
//				val1=false;
//				break;
//				}
//				
//			}
//			for(int i=0;i<str.length(); i++) {
//				if(str1.contains(String.valueOf(str.charAt(i)))) {
//					val=true;
//				}
//				else {
//				val=false;
//				break;
//				}
//				
//			}
//
//		}
//		if(val==false || val1==false) {
//			System.out.println("Not Anagrams");
//		}
//		else {
//			System.out.println("Anagrams");
//
//		}
//		
//		
//	}
//}

String str="Suvendu Samal";
String str1="Suvendu Shekhar Samal";
String str2="Samal Suvendu";
Map<Character, Integer> map=new HashMap<>();
Map<Character, Integer> map1=new HashMap<>();
Map<Character, Integer> map2=new HashMap<>();


for(int i=0;i<str.length();i++){
    if(map.get(str.charAt(i))==null){
        map.put(str.charAt(i),1);
    }
    else{
    map.put(str.charAt(i),map.get(str.charAt(i))+1);
    }
}
for(int i=0;i<str1.length();i++){
    if(map1.get(str1.charAt(i))==null){
        map1.put(str1.charAt(i),1);
    }
    else{
    map1.put(str1.charAt(i),map1.get(str1.charAt(i))+1);
    }
}
for(int i=0;i<str2.length();i++){
    if(map2.get(str2.charAt(i))==null){
        map2.put(str2.charAt(i),1);
    }
    else{
    map2.put(str2.charAt(i),map2.get(str2.charAt(i))+1);
    }
}
System.out.println(map );
System.out.println(map1 );

System.out.println(map2);
System.out.println(map.equals(map1));
System.out.println(map.equals(map2));
System.out.println(map2.equals(map1));

	
}
}