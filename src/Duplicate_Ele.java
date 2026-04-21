import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Duplicate_Ele {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=0;
		int arr[]= {1,4,5,2,7,7,4,1};
		List<Integer> li=new ArrayList<Integer>();
		Map<Integer, Integer> map= new HashMap<>();
		
		while(i<arr.length){
			
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]==arr[j]) {
					li.add(arr[i]);
				}
			}
			i++;
		}
		for(int x=0;x<arr.length;x++) {
			if(map.containsKey(arr[x])){
				map.put(arr[x], map.get(arr[x])+1);
			}
			else{
				map.put(arr[x],1);
			}
		}
		for(Integer k:map.keySet()) {
			if(map.get(k)>1) {
				System.out.println(k);
			}
		}
		
		for(Entry<Integer, Integer> data : map.entrySet())
		{
			System.out.println(data.getKey() +" value " + data.getValue());
		}
System.out.println(map);
System.out.println(map.get(8));

	}

}
