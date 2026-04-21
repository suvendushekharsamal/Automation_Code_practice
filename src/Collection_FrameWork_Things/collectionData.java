package Collection_FrameWork_Things;

public class collectionData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="575260";
		int y=Integer.valueOf(str);
		Object boxed = y;
		System.out.println(y + " data type of Y is : "+ boxed.getClass().getSimpleName());
		int total=836495;
		while(total>9) {
			total=countdigit(total);
		}
		System.out.println("now the value of the total is : "+total);

	}

	private static int countdigit(int total) {
		// TODO Auto-generated method stub
		int sum=0;
		while(total>0) {
			sum=sum+total% 10;
			total=total/10;
		}
		return sum;
	}

}
