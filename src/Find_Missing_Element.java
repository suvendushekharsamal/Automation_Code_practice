
public class Find_Missing_Element {

	public static void main(String[] args) {


		int arr[]= {1,2,3,5,8,6};
		int max=arr[0];
		for(int i:arr) {
			if(max<i) {
				max=i;
			}
		}
		boolean value[]=new boolean[max+1];
		
		for(int i:arr) {
			value[i]=true;
		}
		for(int i=1;i<=max; i++) {
			if(value[i]==false) {
				System.out.print(i+" ");
			}
		}

	}

}
