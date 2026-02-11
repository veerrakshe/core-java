package OnlineShoppingSystem;

public class Electronics extends Product {
	@Override
	void displayDetails() {
		System.out.println("Product Name :- Iphone 16");
		System.out.println("Storage :- 512gb");
		System.out.println("Colour :- Titanium");

	}

	void displayShippingCost() {
		System.out.println("Price :- 700$");
	}
}
