package OnlineShoppingSystem;

public class Admin {
	public static void main(String[] args) {
		Product p = new Electronics();
		p.displayDetails();
		p.displayShippingCost();
		System.out.println("------");
		Product p1 = new Clothing();
		p1.displayDetails();
		p1.displayShippingCost();
		System.out.println("------");
		Product p2 = new Groceries();
		p2.displayDetails();
		p2.displayShippingCost();

	}
}
