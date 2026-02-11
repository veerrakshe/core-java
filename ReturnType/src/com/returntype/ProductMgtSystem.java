package com.returntype;

public class ProductMgtSystem {
	public Order getOrderDetails() {
		Order o = new Order();
		o.orderId = 1;
		o.orderName = "ABC";
		o.orderDate = "123";
		o.orderPrice = 12345;
		return o;
	}

	public Product getProductDetails() {
		Product p = new Product();
		p.pid = 123;
		p.pName = "ABC";
		return p;
	}

	public Customer getCustomerDetails() {
		Customer c = new Customer();
		c.cId = 1;
		c.cName = "Aditya Leukle";
		c.address = "XYZ";
		c.emailId = "lekuleaditya@gmail.com";
		c.cContact = 7020624142l;
		return c;

	}

	public static void main(String[] args) {
		ProductMgtSystem pms = new ProductMgtSystem();
		Product p = pms.getProductDetails();
		System.out.println("---Product Details---");
		System.out.println("Product ID = " + p.pid);
		System.out.println("Product Name = " + p.pName);
		Order o = pms.getOrderDetails();
		System.out.println("---Order Details---");
		System.out.println("Order Id = " + o.orderId);
		System.out.println("Order Name = " + o.orderName);
		System.out.println("Order Date = " + o.orderDate);
		System.out.println("Order Price = " + o.orderPrice);
		Customer c = pms.getCustomerDetails();
		System.out.println("---Customer Details---");
		System.out.println("Customer Id = " + c.cId);
		System.out.println("Customer Name = " + c.cName);
		System.out.println("Customer Address = " + c.address);
		System.out.println("Customer Mail Id = " + c.emailId);
	}

}
