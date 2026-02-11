package ConditionStatements;

public class NestedIfElse2 {

	public static void main(String[] args) {
		int per = 70;
		if (per >= 75) {
			if (per >= 85) {
				if (per >= 90) {
					System.out.println("A+ GRADE");
				} else {
					System.out.println("A GRADE");
				}

			} else {
				System.out.println("B+ GRADE");
			}
		}else {
			System.out.println("B GRADE");
		}

	}

}
