package OnlineShoppingSystem;

public class Groceries extends Product {
	@Override
	void displayDetails() {
		System.out.println("Vegetabels");
		System.out.println("Name :- Onion");
		System.out.println("Quantity :- 5kg");
	}

	@Override
	void displayShippingCost() {
		System.out.println("Cost :- 30rs/kg");
	}

}
