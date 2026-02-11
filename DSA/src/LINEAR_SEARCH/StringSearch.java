package LINEAR_SEARCH;

public class StringSearch {

	public static void main(String[] args) {
		String input = "ASDFGHJKL";

		char Target = 'G';

		char[] charArray = input.toCharArray();

		System.out.println(findElement(charArray, Target));
	}

	public static int findElement(char[] charArray, char Target) {
		for (int i = 0; i < charArray.length; i++) {
			if (Target == charArray[i]) {
				return i;
			}
		}
		return -1;
	}

}
