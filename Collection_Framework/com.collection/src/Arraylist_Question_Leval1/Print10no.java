package Arraylist_Question_Leval1;

import java.util.ArrayList;
import java.util.List;

public class Print10no {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<Integer>();

		list.add(0, 23);
		list.add(1, 45);
		list.add(2, 56);
		list.add(3, 89);
		list.add(4, 76);
		list.add(98);
		list.add(6, 34);
		list.add(7, 23);
		list.add(8, 56);
		list.add(9, 56);
		list.add(null);

		System.out.println(list);

		System.out.println(list.indexOf(98));
		System.out.println(list.get(5));
	}
}
