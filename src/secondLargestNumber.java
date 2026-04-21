import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;

import org.apache.poi.hpsf.Array;

public class secondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// one way
		int arr[] = { 12, 42,42, 54, 21, 23, 19, 56, 43 };
		TreeSet<Integer> set = new TreeSet<>();
		for (int i : arr) {
			set.add(i);
		} 
		set.remove(set.last());
		System.out.println(set.last());
		
		

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}

		System.out.println(arr[1]);
		
		
	}

}
