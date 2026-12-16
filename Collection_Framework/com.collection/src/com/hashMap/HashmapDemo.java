package com.hashMap;

import java.util.HashMap;
import java.util.Map;

public class HashmapDemo {

	public static void main(String[] args) {
		Map<String, String> map = new HashMap<>();

		map.put("name", "Ajay");
		map.put("aaaaa", "Agwan");
		map.put("Car", "Developer");
		map.put("admin", "Ajay");
		map.put("name", "Soham");
		map.put("bbbbb", null);
		map.put(null, null);
		map.put("xyz", null);
		map.put("name", "Sidhu");
		map.put("sss", "vdsa");

//		System.out.println(map.containsKey("Car"));
//		System.out.println(map.isEmpty());
//		System.out.println(map.entrySet());
//		System.out.println(map.remove("bbbbb"));
//
//		System.out.println(map.replace("aaaaa", "Java-Developer"));
		System.out.println(map);

		System.out.println(map.size());

		for (Map.Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + "=" + entry.getValue());

		}
	}

}
