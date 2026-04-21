 
public class Array_Val_Upadatation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String arr[]= {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
		for(int i=0;i<arr.length;i++){
			String str=arr[i];
			String str1="";
			str1=str.substring(0,3);
//			for(int j=0;j<3;j++) {
//				str1=str1+str.charAt(j);
//			}
			arr[i]=str1;
			
		}
		for(int i=0;i<arr.length;i++){
		System.out.println(arr[i]);
		}
	}

}
