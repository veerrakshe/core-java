package String;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Basics {

	public static void main(String[] args) {

		String s = "Hello";
		String s1 = "ellHo";
		String s3 = "eduction";
		String s4 = "programming";

		reverseString(s);
		System.out.println(palindrom(s));
		anagram(s, s1);
		vowels(s3);
		duplicates(s4);
		firstNonRepeatedCharacter();
		reverseString();
		reverseEachWord();
		uniqueCharacter();
	}

	private static void reverseString(String s) {

		char[] cs = s.toCharArray();

		int start = 0;
		int end = cs.length - 1;

		while (start < end) {

			char temp = cs[start];
			cs[start] = cs[end];
			cs[end] = temp;

			start++;
			end--;
		}

		System.out.println(new String(cs));
	}

	private static boolean palindrom(String s2) {

		String string = s2.toLowerCase();

		int start = 0, end = string.length() - 1;

		boolean isPalindrom = true;

		while (start < end) {

			if (string.charAt(start) != string.charAt(end)) {
				isPalindrom = false;
				break;
			}
			start++;
			end--;
		}
		return isPalindrom;
	}

	private static void anagram(String s, String s1) {

		char[] cs = s.toCharArray();
		char[] cs2 = s1.toCharArray();

		Arrays.sort(cs);
		Arrays.sort(cs2);

		System.out.println(Arrays.equals(cs, cs2));
	}

	private static void vowels(String s3) {

		String string = s3.toLowerCase();
		int count = 0;

		char[] cs = string.toCharArray();

		for (int i = 0; i < cs.length; i++) {

			if (cs[i] == 'a' || cs[i] == 'e' || cs[i] == 'i' || cs[i] == 'o' || cs[i] == 'u') {
				count++;
			}
		}
		System.out.println(count);
	}

	private static void duplicates(String s4) {

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char c : s4.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);

		}

		for (char c : map.keySet()) {

			if (map.get(c) > 1) {
				System.out.println(c);
			}
		}

	}

	private static void firstNonRepeatedCharacter() {

		String s = "swiss";
		Map<Character, Integer> map = new HashMap<>();

		for (char c : s.toCharArray())
			map.put(c, map.getOrDefault(c, 0) + 1);

		for (char c : s.toCharArray()) {
			if (map.get(c) == 1) {
				System.out.println(c);
				break;
			}
		}
	}

	private static void reverseString() {
		String s = "I love Java";
		String[] words = s.split(" ");

		for (int i = words.length - 1; i >= 0; i--) {
			System.out.print(words[i] + " ");
		}

		System.out.println();

	}

	private static void reverseEachWord() {
		String s = "I love Java programming";

		String[] words = s.split(" ");

		StringBuilder result = new StringBuilder();

		for (String word : words) {
			result.append(new StringBuilder(word).reverse());
			result.append(" ");
		}

		System.out.println(result.toString().trim());

	}

	public static void uniqueCharacter() {

		String s = "swiss";

		// Step 1: count frequency
		Map<Character, Integer> map = new HashMap<>();

		for (char c : s.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		// Step 2: find first unique
		for (char c : s.toCharArray()) {
			if (map.get(c) == 1) {
				System.out.println("First unique character: " + c);
				break;
			}
		}

	}

}
