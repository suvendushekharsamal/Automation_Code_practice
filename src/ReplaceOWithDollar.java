
public class ReplaceOWithDollar {

	public static void main(String[] args) {
		String input = "tomorrow";
		StringBuilder result = new StringBuilder();
		
		String arr[]=input.split("");
		System.out.println(arr[4]);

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

		System.out.println(result); // Output: t$m$$rr$$$w
	}
}
