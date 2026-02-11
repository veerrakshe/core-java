public class Order {
	int oid = 123;
	String name = "xyz";
	String address = "abc";

	public void orderDetail() {
		System.out.println("--ORDER DETAILS--");
		System.out.println("Name:- xyz" + "\nPrice:- 1000");
		Order o1 = new Order();
		System.out.println(o1.oid);
		System.out.println(o1.name);
		System.out.println(o1.address);
	}

	public void customerDetails() {
		String customerAddress = "ABC";
		System.out.println("--CUSTOMER DETAILS--");
		System.out.println("Name:- Veer" + "\nContact:- 7020624142");
		System.out.println(customerAddress);
	}

	public static void main(String[] args) {
		System.out.println("---HELLO---");
		Order o = new Order();
		o.orderDetail();
		o.customerDetails();
	}

}
