//1. Create 5 product objects.
//2. Add all products to an ArrayList.
//3. Display all products.
//4. Find products with price greater than ₹10,000.
//5. Find products with quantity less than 5.
//6. Find the most expensive product.
//7. Calculate total inventory value (price × quantity).
//8. Find expired products.
//9. Apply a 10% discount.
//10. Sort products by price.

package RealWorld_Problem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductArraylist {

	public static void main(String[] args) {

		List<Product> p = new ArrayList<Product>();

//		we have option of get value 

//		Product p1 = new Product();
//		p1.id = 101;
//		p1.name = "Laptop";
//		p1.price = 56000;
//		p1.category = "Electrics";
//		p1.quantity = 2;
//		p1.brand = "Dell";
//
//		Product p2 = new Product();
//		p1.id = 103;
//		p1.name = "Mobile";
//		p1.price = 23500;
//		p1.category = "Electrics";
//		p1.quantity = 2;
//		p1.brand = "Vivo";
//
//		Product p3 = new Product();
//		p1.id = 104;
//		p1.name = "Grinder";
//		p1.price = 1200;
//		p1.category = "Electrics";
//		p1.quantity = 2;
//		p1.brand = "Bajaj";
//
//		Product p4 = new Product();
//		p1.id = 191;
//		p1.name = "Laptop";
//		p1.price = 59000;
//		p1.category = "Electrics";
//		p1.quantity = 2;
//		p1.brand = "hp";
//
//		p.add(p1);
//		p.add(p2);
//		p.add(p3);
//		p.add(p4);
//
		////		System.out.println(p);
//
//		for (int i = 0; i < p.size(); i++) {
//			System.out.println(p.get(i));
//		}

//		2nd way of Creating object and reduce line of code

//		Product prd = new Product(1001, "Cooler", 24500, 2, "Electrics", "Bajaj");
//
//		Product prd1 = new Product(102, "fan", 3500, 5, "electrical", "olo");
//
//		Product prd2 = new Product(1003, "Charger", 350, 5, "electrical", "nokia");
//		Product prd3 = new Product(104, "Watch", 3500, 5, "watch", "titanic");
//		Product prd4 = new Product(106, "bike", 125000, 5, "electrical", "ola");
//		Product prd5 = new Product(100, "Scooty", 115000, 5, "Petrol", "tvs");
//		Product prd6 = new Product(109, "book", 340, 5, "Army bharti", "Thokla");

//		p.add(prd);
//		p.add(prd1);
//		p.add(prd2);
//		p.add(prd3);
//		p.add(prd4);
//		p.add(prd5);
//		p.add(prd6);

//		System.out.println(p);

//		

//		we have third way of direct get value  using constructor 

		p.add(new Product(1001, "Cooler", 24500, 2, "Electrics", "Bajaj"));
		p.add(new Product(104, "Watch", 3500, 5, "watch", "titanic"));
		p.add(new Product(106, "bike", 125000, 2, "electrical", "ola"));
		p.add(new Product(100, "Scooty", 115000, 5, "Petrol", "tvs"));
		p.add(new Product(109, "book", 340, 15, "Army bharti", "Thokla"));

//		Iterator<Product> itr = p.iterator();
//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//
//		}

//		for (Product product : p) {
//			System.out.println(product);

//			//4. Find products with price greater than ₹10,000.

//			if (product.getPrice() > 1000) {
//				System.out.println(product);
//			}

//			5. Find products with quantity less than 5.

//			if (product.getQuantity() < 5) {
//				System.out.println(product);
//
//			}

		// 6. Find the most expensive product.

//			Product mostexpensive = p.get(0);
//			if (product.getPrice() > mostexpensive.getPrice()) {
//				mostexpensive = product;
//				System.out.println("Most expensive Product of :" + mostexpensive);
//			}

		// 7. Calculate total inventory value (price × quantity).

		double totalinventory = 0;
		for (Product product : p) {
			double inventory = product.getPrice() * product.getQuantity();
			double total = totalinventory + inventory;
			System.out.println(total);

		}

	}

}
