package Arraylist_Question_Leval1;

import java.util.ArrayList;
import java.util.List;

public class Find_SumOf_All_Elements {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(45);
		list.add(21);
		list.add(34);
		list.add(54);
		list.add(65);
		list.add(44);
		list.add(31);
		list.add(91);

		System.out.println(list);
		int sum = 0;

		for (int i = 0; i < list.size(); i++) {
			sum += list.get(i);
		}
		System.out.println("sum of digits:" + sum);

	}
}
