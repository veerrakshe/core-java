package OnlineShoppingSystem;

public class Clothing extends Product {
	void displayDetails() {
		System.out.println("Cloth Type :- Tshirt");
		System.out.println("Brand :- SUPERDRY");
		System.out.println("Size :- XL");
		System.out.println("Fit :- Regular");
	}

	@Override
	void displayShippingCost() {
		System.out.println("Price :- 4999rs");
	}

}
