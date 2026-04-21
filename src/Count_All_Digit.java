
public class Count_All_Digit {

	
	
	public int countVal( int val) {
		int no=val;
		int sum=0;
		while(no>0) {
			sum=sum+no%10;
			no=no/10;
		}
		;
		return sum;
	}
	public static void main(String[] args) {
		int Total=197536;
		Count_All_Digit CAD=new Count_All_Digit();
		
		 while(Total>9) {
			 Total=CAD.countVal(Total);
		 }
	if(Total<10) {
		System.out.println(Total  );
	}
		 
	}

}
