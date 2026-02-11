package ParametrizedMethod;

public class Practice1 {
	public void displayProductDetails(Product p2) {
		System.out.println("PRODUCT ID = " + p2.pid);
		System.out.println("PRODUCT NAME = " + p2.pname);
		System.out.println("PRODUCT PRICE = " + p2.price);

	}

	public void displayProductAndOrderDetailsCustomerDetails(Product p3, Order o1, Customer c) {
		System.out.println("---PRODUCT DETAILS");
		System.out.println("PRODUCT ID = " + p3.pid);
		System.out.println("PRODUCT NAME = " + p3.pname);
		System.out.println("PRODUCT PRICE = " + p3.price);
		System.out.println("---ORDER DETAILS---");
		System.out.println("ORDER ID = " + o1.oid);
		System.out.println("ORDER DATE = " + o1.orderDate);
		System.out.println("---Customer Details---");
		System.out.println("Customer ID = " + c.customerId);
		System.out.println("Customer Name = " + c.customerName);
	}

	public static void main(String[] args) {
		Practice1 p = new Practice1();
		Product p1 = new Product();
		p1.pid = 1;
		p1.pname = "Aditya";
		p1.price = "1$";
		p.displayProductDetails(p1);
		Order o = new Order();
		o.oid = 1;
		o.orderDate = "24-04-2004";
		Customer c1 = new Customer();
		c1.customerId = 01;
		c1.customerName = "Veer";
		p.displayProductAndOrderDetailsCustomerDetails(p1, o, c1);
	}
}
