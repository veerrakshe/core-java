package ArrayExample1;

public class OnlineShoppingMgt {
	public static void main(String[] args) {
		ProductDetails P = new ProductDetails();
		Order[] arrayOrder = P.addOrderDetails();
		System.out.println("---ORDER DETAILS---");
		Order o = arrayOrder[0];
		System.out.println("--1st Order--");
		System.out.println(" Oid = " + o.getOid() + "\n" + " OrderName = " + o.getOname() + "\n" + " Order Date = "
				+ o.getOdate());
		Order o1 = arrayOrder[1];
		System.out.println("--2nd Order--");
		System.out.println(" Oid = " + o1.getOid() + "\n" + " OrderName = " + o1.getOname() + "\n" + " Order Date = "
				+ o1.getOdate());
		Order o2 = arrayOrder[2];
		System.out.println("--3rd Order--");
		System.out.println(" Oid = " + o2.getOid() + "\n" + " OrderName = " + o2.getOname() + "\n" + " Order Date = "
				+ o2.getOdate());

		Product[] arrayProduct = P.addProductDetails();
		System.out.println("          ");
		System.out.println("---PRODUCT DETAILS---");

		Product p = arrayProduct[0];
		System.out.println("--1st Product Details--");
		System.out.println(
				" Pid = " + p.getPid() + "\n" + " ProductName = " + p.getPname() + "\n" + " Price = " + p.getPrice());

		Product p1 = arrayProduct[1];
		System.out.println("--2nd Product Details--");
		System.out.println(" Pid = " + p1.getPid() + "\n" + " ProductName = " + p1.getPname() + "\n" + " Price = "
				+ p1.getPrice());

		Product p2 = arrayProduct[2];
		System.out.println("--3rd Product Details--");
		System.out.println(" Pid = " + p2.getPid() + "\n" + " ProductName = " + p2.getPname() + "\n" + " Price = "
				+ p2.getPrice());

		Customer[] arrayCustomer = P.addCustomerDetails();
		System.out.println("     ");
		System.out.println("---CUSTOMER DETAILS");

		Customer c = arrayCustomer[0];
		System.out.println("--1st Customer Detail--");
		System.out.println(" Customer Name = " + c.getName() + "\n" + " Customer Email = " + c.getEmailid() + "\n"
				+ " Phone no. = " + c.getPhoneno());

		Customer c1 = arrayCustomer[1];
		System.out.println("--2nd Customer Detail--");
		System.out.println(" Customer Name = " + c1.getName() + "\n" + " Customer Email = " + c1.getEmailid() + "\n"
				+ " Phone no. = " + c1.getPhoneno());

		Customer c2 = arrayCustomer[2];
		System.out.println("--3rd Customer Detail--");
		System.out.println(" Customer Name = " + c2.getName() + "\n" + " Customer Email = " + c2.getEmailid() + "\n"
				+ " Phone no. = " + c2.getPhoneno());

	}

}
