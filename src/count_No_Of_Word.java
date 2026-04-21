  import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class count_No_Of_Word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "india is my country. my country is india      ";
		String arr[]=str.trim().replaceAll("[^a-z A-Z ]", "").split(" ");
		//String arr[]=str.split(" ");
		Map<String, Integer> occurance = new HashMap<>();
		for(String word : arr) {
			System.out.println(word);
			if(occurance.get(word)!=null) {
				occurance.put(word, occurance.get(word)+1);
			}
			else {
				occurance.put(word, 1);
			}
		}
		for(Entry<String, Integer> data:occurance.entrySet()) {
              System.out.println(data.getKey()+ " value of this Key: "+ data.getValue());
	}
		for(String str1 : arr) {
			System.out.println(str1.length() + " " + arr.length + " " + str1);
		}

}}
