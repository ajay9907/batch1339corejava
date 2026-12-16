package com.hashMap;

import java.util.Map;

public class TreeMap {
	public static void main(String[] args) {
		Map<Integer, String> map = new java.util.TreeMap<Integer, String>();
		map.put(1123, "Ajay");
		map.put(11, "Agwan");
		map.put(1013, null);
		map.put(122, "xyz");
		map.put(54, null);
		map.put(23, "Beed");
		
		System.out.println(map);

	}
}

//all over same as it is hashmap and linkedhashmap but only difference inside treemap not allowed null key , also it is sorted using keys.