import java.util.ArrayList;
import java.util.List;

public class conversionOfData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list=new ArrayList<Integer>();
		list.add(12);
		list.add(13);
		list.add(14);
		list.add(15);
		list.add(16);
		System.out.println(list);
		int arr[]=new int[list.size()];
		for(int i=0;i<arr.length;i++) {
			arr[i]=list.get(i);
		}
		for(int j: arr) {
		System.out.println(j);
		}
		String str=new String("RutherFord");
		String Str1=str.concat("smaser");
		System.out.println(Str1.indexOf('R'));
		String str1=new String("Rutrd");
		String str2=new String("Rord");
		String concat="";
		for(int i=0;i<str.length();i++) {
			String s= String.valueOf(str.charAt(i));
			if(str1.contains(s) && str2.contains(s)) {
			
				concat=concat+s;
		}
	}
         System.out.println(concat);
	}
	}
