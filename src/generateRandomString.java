import java.util.UUID;

public class generateRandomString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str=UUID.randomUUID().toString();
		System.out.println( str=str.replace("-", ""));
		str=str.substring(0,7);
		System.out.println(str);

	}

}
