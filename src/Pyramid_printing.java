
public class Pyramid_printing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=0;i<5;i++) {
			String str="";
			for(int j=1;j<=i*2+1;j++) {
				str=str + "*";
			}
			System.out.println(str);
		}

	}

}
