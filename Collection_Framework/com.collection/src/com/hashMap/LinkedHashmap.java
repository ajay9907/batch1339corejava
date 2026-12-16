package com.hashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashmap {
	public static void main(String[] args) {

		Map<String, String> map = new LinkedHashMap<String, String>();

		map.put("name", "Sakshi");
		map.put("mobile", "motorola");
		map.put("pen", "ballpen");
		map.put(null, null);
		map.put("name", "Ajay");
		map.put("city", null);
		map.put("color", null);
		map.put(null, "red");
		map.put(null, "xyz");

		System.out.println(map);

		// all over same as it is Hash map but only one difference in linkedHashmap
		// insertion order maintain.
	}

}
