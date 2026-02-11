package Calculator;

public class Calculator {
	public int Addition(int i, int j) {
		int sum = i + j;
		return sum;
	}

	public int Substraction(int a, int b) {
		int sub = a - b;
		return sub;
	}

	public int Multiplication(int v, int d) {
		int mul = v * d;
		return mul;
	}

	public int Division(int p, int l) {
		int div = p / l;
		return div;
	}

	public static void main(String[] args) {
		Calculator c = new Calculator();
		System.out.println("---Basic Calculator---");
		int sum = c.Addition(10, 20);
		System.out.println("Sum of Two Numbers = " + sum);
		int sub = c.Substraction(10, 20);
		System.out.println("Sub of Two Numbers = " + sub);
		int mul = c.Multiplication(10, 20);
		System.out.println("Multiplication of Two Numbers = " + mul);
		int div = c.Division(10, 20);
		System.out.println("Division of Two Numbers = " + div);

	}
}
