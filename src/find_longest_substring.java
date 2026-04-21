 import java.util.HashSet;

public class find_longest_substring {

			
		    public static String findLongestSubstring(String s) {
		        int start = 0; // left pointer of window
		        int end = 0;   // right pointer of window
		        int maxLength = 0;
		        int maxStart = 0; // track where longest substring starts

		        HashSet<Character> seen = new HashSet<>();

		        while (end < s.length()) {
		            char current = s.charAt(end);

		            // If character not in set, expand window
		            if (!seen.contains(current)) {
		                seen.add(current);
		                end++;
		                // update max length if needed
		                if (end - start > maxLength) {
		                    maxLength = end - start;
		                    maxStart = start;
		                }
		            } else {
		                // If duplicate found, shrink window from left
		                seen.remove(s.charAt(start));
		                start++;
		            }
		        }
		        System.out.println(seen);

		        // Return the longest substring
		        return s.substring(maxStart, maxStart + maxLength);
		    }

		    public static void main(String[] args) {
		        String input = "abcabcbtutrl6";
		        String longest = findLongestSubstring(input);
		        System.out.println("Longest substring without repeating characters: " + longest);
		    }


	}