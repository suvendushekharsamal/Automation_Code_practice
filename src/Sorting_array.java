import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Sorting_array {
//	Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
//			Output: [9,4]
//	Convert the string "tomorrow" to "t$m$$rr$$$w" by replacing each 'o' with increasing number of '$' signs.
	 
	public static void main(String[] args) {
		
		        String input = "tomorrow";
		        StringBuilder result = new StringBuilder();
		        
		        int count = 1; // number of '$' signs to insert
		        
		        for (char c : input.toCharArray()) {
		            if (c == 'o') {
		                // append 'count' number of '$'
		                for (int i = 0; i < count; i++) {
		                    result.append('$');
		                }
		                count++; // increase count for next 'o'
		            } else {
		                result.append(c);
		            }
		        }
		        
		        System.out.println(result.toString()); // Output: t$m$$rr$$$w
		    }
		
	}


//#####################################################33
//
//public class Sorting_array {
//	 
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		int arr[] = {10,7,3,5,6,7,8};
//		for(int i=0;i<arr.length;i++) {
//			for(int j=i+1;j<arr.length;j++){
//				if(arr[i]>arr[j]) {
//					int x=arr[i];
//					arr[i]=arr[j];
//					arr[j]=x;
//				}
//			}
//		}
//System.out.println(arr[arr.length-2]);
// 
//	}
// 
//}
//
//#####################################################33
//
//import java.util.ArrayList;
//import java.util.HashSet;
//import java.util.Set;
//import java.util.TreeSet;
// 
//public class Sorting_array {
////	Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
////			Output: [9,4]
//	public static void main(String[] args) {
//	int arr[]= {4,9,5};
//	Set<Integer> list=new HashSet<>();
//	int arr2[]= {9,4,9,8,4};
//	for(int i=0;i<arr.length;i++) {
//		for(int j=0;j<arr2.length;j++) {
//			if(arr[i]==arr2[j]) {
//				list.add(arr[i]);
//			}
//		}
//	}
//	System.out.println(list);
// 
//	}
// 
//}
