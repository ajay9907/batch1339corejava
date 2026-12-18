package com.ContactBook;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
	public static void main(String[] args) {

		HashMap<Integer, Contact> map = new HashMap<Integer, Contact>();

		Contact c = new Contact();
		c.setId(101);
		c.setName("Ajay");
		c.setEmail("ajyaa@gmail.com");
		c.setCity("Pune");
		c.setPhoneNo("8765432134");

		map.put(c.getId(), c);

		for (Integer id : map.keySet()) {
			System.out.println(map.get(id));

		}

	}
}
