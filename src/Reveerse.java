
public class Reveerse {

	
	    public static void main(String[] args) {
	        System.out.println("Try programiz.pro");
	        String str="Suvendu Shekhar Samal";
	        StringBuffer sb=new StringBuffer();
	        
	        for(int i=str.length()-1;i>=0;i--){
	            sb.append(str.charAt(i));
	        }
	        System.out.println(sb);
	    }
	}

