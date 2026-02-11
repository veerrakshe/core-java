package WhileLoops;

public class example1 {
	public static void main(String[] args) {
		int n = 1;
		while (n <= 100) {
			int i = 1;
			while (i <= 10) {
				System.out.println(n + " " + "*" + " " + i + " " + "= " + n * i);
				i++;
			}
			n = n + 1;
		}
	}
}
