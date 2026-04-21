
public class Reverse_word_in_sentences {

	    public static void main(String[] args) {
	        String sentence = "Hello World!  How are you?";
	        System.out.println("Original: " + sentence);
	        System.out.println("Reversed: " + reverseWords(sentence));
	        System.out.println("Reversed Word: " + reverseWordOrder(sentence));
	    }


	    public static String reverseWordOrder(String sentence) {
	        String[] words = sentence.trim().split("\\s+");
	       

	        int start=0;
	        int end=words.length -1;
	        
	        while(start < end) {
	        	String temp=words[start];
	        	words[start]=words[end];
	        	words[end]=temp;
	        			start++;
	        	        end--;
	        }
	        StringBuilder sb = new StringBuilder();
	        for (String word : words) {
	            sb.append(word).append(" "); // Adding space after each word
	        }
	        return sb.toString().trim(); // Remove trailing space
	        
	        //return reversedSentence.toString().trim();
	    }


		public static String reverseWords(String sentence) {
	        char[] chars = sentence.toCharArray();
	        int start = 0;
	       
            
	        for (int i = 0; i < chars.length; i++) {
	           if(chars[i]==' ') {
	        	   start = i+1;
	           }
	           else if(i==chars.length-1 || chars[i+1]==' '){
	        	   reverse(chars, start, i);
	           }
	    }
	        return new String(chars);  
	  }

		private static void reverse(char[] chars, int start, int end) {
			// TODO Auto-generated method stub
			while(start<end) {
			char temp = chars[end];
			chars[end]=chars[start];
			chars[start]= temp; 
 			start++;
			end--;
			
		}
		}
	    

}


