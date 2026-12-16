package Arraylist_Question_Leval1;

//2. Add 5 student names to an ArrayList and display them.

import java.util.ArrayList;

public class Student {
	public static void main(String[] args) {

		ArrayList<String> list = new ArrayList<String>();

		list.add("Ajay");
		list.add("Shyam");
		list.add("Samadhan");
		list.add("Umesh");
		list.add("Sumesh");

//		System.out.println(list);

//		System.out.println(list.size());

//		access the first and last element 
//
//		System.out.println(list.getFirst());

//		System.out.println(list.getLast());

//		System.out.println(list.contains("Ajay"));

//		System.out.println(list.lastIndexOf("Sumesh"));

//		for (int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//		}

//		System.out.println(list.get(1));

//		System.out.println(list.remove("Sumesh"));

//		list.set(1, "India");//  Update an element using set().
		System.out.println(list);

//		System.out.println("=================================");

//		// 2nd way of iterating using foreach loop.
//		for (String s : list) {
//			System.out.println(s);
//
//		}
//		// 3d way of using iterator()
//
//		Iterator<String> itr = list.iterator();
//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//
//		}

		// 4th way of iterating using list iterator

//		ListIterator<String> litr = list.listIterator();
//		while (litr.hasNext()) {
//			System.out.println(litr.next());
//
//		}

	}
}
