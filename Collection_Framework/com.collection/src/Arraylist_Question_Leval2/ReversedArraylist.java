package Arraylist_Question_Leval2;

import java.util.ArrayList;
import java.util.List;

public class ReversedArraylist {
	public static void main(String[] args) {

		List<Integer> al = new ArrayList<Integer>();
		al.add(32);
		al.add(56);
		al.add(54);
		al.add(90);
		al.add(65);
		al.add(56);
		al.add(65);
		al.add(32);

//		System.out.println(al);

//		for (int i = al.size() - 1; i >= 0; i--) {
//			System.out.println(al.get(i));
//
//		}

		// remove duplicate element using nested for loop

		for (int i = 0; i < al.size(); i++) {
			for (int j = i + 1; j < al.size(); j++) {
				if (al.get(i).equals(al.get(j))) {
					al.remove(j);
					j--;
				}
			}
			System.out.println("Removed Elements :" + al);

		}

	}

}
