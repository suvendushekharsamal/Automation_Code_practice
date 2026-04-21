
public class Pravat_Jena {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="hello world this world is full of wonder";
		String arr[]=str.split(" ");
		for(int i=0;i<arr.length;i++) {
			String str1=arr[i];
			String str2=str1.toUpperCase();
			String str3=str2.substring(0, 1) + str1.substring(1);
			arr[i]=str3;
		}
		for(int i=arr.length-1;i>=0;i--) {

		System.out.println(arr[i]);
		}

	}

}
