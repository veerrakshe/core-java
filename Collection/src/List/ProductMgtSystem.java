package List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductMgtSystem {
	public static void main(String[] args) {
		Order o = new Order();
		o.setOid(1);
		o.setoName("abc");
		o.setCustomerName("Veer");
		o.setAddress("Pune");

		Order o1 = new Order();
		o1.setOid(2);
		o1.setoName("xyz");
		o1.setCustomerName("Aditya");
		o1.setAddress("Pune");

		Order o2 = new Order();
		o2.setOid(3);
		o2.setoName("ABC");
		o2.setCustomerName("Kshitij");
		o2.setAddress("Pune");

		List<Order> listOfOrders = new ArrayList<Order>();
		listOfOrders.add(o);
		listOfOrders.add(o1);
		listOfOrders.add(o2);

		Product p = new Product();
		p.setPid(01);
		p.setPname("Water Bottle");
		p.setOrderList(listOfOrders);
		System.out.println("---Iterator Method---");

		Iterator<Order> itr = listOfOrders.iterator();
		while (itr.hasNext()) {
			Order ordr = itr.next();
			System.out.println(p.getPid() + " " + p.getPname() + " " + ordr.oid + " " + ordr.oName + " "
					+ ordr.customerName + " " + ordr.address);
		}
		System.out.println("---For each  Loop ---");
		for (Order od : listOfOrders) {
			System.out.println(p.getPid() + " " + p.getPname() + " " + od.oid + " " + od.oName + " " + od.customerName
					+ " " + od.address);
		}

	}

}
