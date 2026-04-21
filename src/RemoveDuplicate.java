
//1. String & Collections
//- Question: Write a Java program to remove duplicate characters from a string without using Set.
//- Why it’s asked: Tests your knowledge of loops, arrays, and string manipulation.


public class RemoveDuplicate {
	
	public static void main(String args[]) {
		String str="afdtarldyr";
		String str1="";
		for(int i=0;i<str.length();i++) {
			if(str1.contains(""+str.charAt(i))) {
				continue;
			}
			else {
				str1=str1+str.charAt(i);
			}
		}
		System.out.println(str1);
		
	}

}
