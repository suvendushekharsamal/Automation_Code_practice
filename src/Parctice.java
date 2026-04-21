import java.util.HashMap;
import java.util.Map;

public class Parctice {

	public static void main(String[] args) {
		
		      int arr[]= {1,43,3,24,56,55,54,23};
		      for(int data:arr) {
		    	  System.out.println(data);
		      }
		     
		      String str = "Suvendu Shekhar Samal";
		      StringBuffer sb=new StringBuffer(str);
		      System.out.println(sb.reverse());
		      Map<Character, Integer> map=new HashMap<>();
		      for(int i=0;i<str.length();i++){
		          if(map.get(str.charAt(i))==null){
		              map.put(str.charAt(i),1);
		          }
		          else {
		        	  map.put(str.charAt(i),map.get(str.charAt(i))+1);
		          }
		      }
		      
		        System.out.println(map);
		        int no=1939475;
		        while(no>9) {
		        	no=Addition(no);
		        }
		        System.out.println("value is :"+no);
	}

	private static int Addition(int no) {
		// TODO Auto-generated method stub
		int sum=0;
		while(no>0) {
			sum=sum+no%10;
			no=no/10;
			
		}
		return sum;
	}
	 
		 
		
//		// TODO Auto-generated method stub
//		String str = "I am from puri jaganath Dham";
//		char[] ch=str.toCharArray();
//
//		int start=0;
//		int end=0;
//		for(int i=0;i<str.length();i++) {
//			 if(ch[i]==' ') {
//	        	   start = i+1;
//	           }
//			 else if(i==ch.length-1 || ch[i+1]==' '){
//	        	   reverse(ch, start, i);
//	           }
//			 
//		}
//		 
//		System.out.println(new String(ch));
//	}
//
//	private static void reverse(char[] ch, int start, int i) {
//		// TODO Auto-generated method stub
//		while(start<i) {
//			char chr=ch[start];
//			ch[start]=ch[i];
//			ch[i]=chr;
//			start++;
//			i--;
//		}
//		
	}


