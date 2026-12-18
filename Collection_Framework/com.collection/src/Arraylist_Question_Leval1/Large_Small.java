package Arraylist_Question_Leval1;

import java.util.ArrayList;
import java.util.List;

public class Large_Small {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<Integer>();
		list.add(67);
		list.add(54);
		list.add(99);
		list.add(44);
		list.add(21);
		list.add(33);

//		System.out.println(list);

		int large = Integer.MIN_VALUE;
		int small = Integer.MAX_VALUE;

		for (int i = 0; i < list.size(); i++) {
			int num = list.get(i);

			if (num > large) {
				large = num;

			}
			if (num < small) {
				small = num;
			}
		}
		System.out.println("Large number of:" + large);

		System.out.println("small no of :" + small);
	}
}
