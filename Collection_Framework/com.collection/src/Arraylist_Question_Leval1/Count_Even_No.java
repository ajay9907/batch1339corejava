package Arraylist_Question_Leval1;

import java.util.ArrayList;
import java.util.List;

//10. Count even and odd numbers in an ArrayList.

public class Count_Even_No {
	public static void main(String[] args) {

		List<Integer> al = new ArrayList<Integer>();
		al.add(12);
		al.add(43);
		al.add(87);
		al.add(65);
		al.add(65);

		int even = 0;
		int odd = 0;

		for (int i = 0; i < al.size(); i++) {

			int num = al.get(i);
			if (num % 2 == 0) {
				even++;
			}
			if (num % 3 == 0) {
				odd++;
			}
		}
		System.out.println("Even number of :" + even);
		System.out.println("Odd number of :" + odd);

	}
}
