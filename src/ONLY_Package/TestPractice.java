package ONLY_Package;

public class TestPractice {

	public static void main(String[] args) {
		String str="ISTanbulak";
		String str1="";
		//program for reverse the word
		for(int i=0;i<str.length();i++) {
			str1=str.charAt(i)+str1;
		}
		System.out.println(str1.toLowerCase());
		StringBuffer SB=new StringBuffer(str);
		System.out.println(SB.reverse());
	}

} 
