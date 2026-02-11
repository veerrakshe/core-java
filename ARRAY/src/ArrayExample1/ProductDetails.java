package ArrayExample1;

public class ProductDetails {
	public Order[] addOrderDetails() {
		Order o = new Order();
		o.setOid(1);
		o.setOname("Order1");
		o.setOdate("01/01/2025");

		Order o1 = new Order();
		o1.setOid(2);
		o1.setOname("Order2");
		o1.setOdate("10/01/2025");

		Order o2 = new Order();
		o2.setOid(3);
		o2.setOname("Order3");
		o2.setOdate("15/01/2025");

		Order[] arrayOfOrder = { o, o1, o2 };

		return arrayOfOrder;
	}

	public Product[] addProductDetails() {
		Product p = new Product();
		p.setPid(01);
		p.setPname("Product1");
		p.setPrice(1000);

		Product p1 = new Product();
		p1.setPid(02);
		p1.setPname("Product2");
		p1.setPrice(2000);

		Product p2 = new Product();
		p2.setPid(03);
		p2.setPname("Product3");
		p2.setPrice(3000);
		Product[] arrayOfProduct = { p, p1, p2 };
		return arrayOfProduct;

	}

	public Customer[] addCustomerDetails() {
		Customer c = new Customer();
		c.setName("Veer");
		c.setEmailid("6111raksheveer@gmail.com");
		c.setPhoneno(7020624141l);

		Customer c1 = new Customer();
		c1.setName("Aditya");
		c1.setEmailid("adityalekule@gmail.com");
		c1.setPhoneno(123456789l);

		Customer c2 = new Customer();
		c2.setName("Kshitij");
		c2.setEmailid("rokadekshitij@gmail.com");
		c2.setPhoneno(987654321l);

		Customer[] arrayOfCustomer = { c, c1, c2 };

		return arrayOfCustomer;
	}

}
