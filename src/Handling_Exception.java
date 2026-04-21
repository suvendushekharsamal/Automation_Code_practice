
public class Handling_Exception {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		
		int a=12;
		int b=0;
		try {
		int c=a/b;
		System.out.println("print value of c : " + c);
		}
		 
		catch(ArithmeticException ae) {
			System.out.println("exception coming because of 0 : "+ae );
		}
	}

}
