
public class selection_sort {

	public static void main(String[] args) {

 int arr[]= {5,3,9,1,0,0};
    selectionSort(arr);
    printArray(arr);
	}

	private static void printArray(int[] arr) {
		// TODO Auto-generated method stub
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
	}

	private static void selectionSort(int[] arr) {
		// TODO Auto-generated method stub
		int len=arr.length;
		
		for(int i=0;i<len;i++) {
			int minindex=-1;
			int min=Integer.MAX_VALUE;
			for(int j=i;j<len;j++)
			{
				if(arr[j]<min) {
					min=arr[j];
					minindex=j;
				}
			}
			int temp=arr[minindex];
			arr[minindex]=arr[i];
			arr[i]=temp;
		}
		
	}

}
