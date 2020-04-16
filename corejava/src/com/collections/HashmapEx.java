package com.collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashmapEx
{
	public static void main(String[] args)
	{
		HashMap hs = new HashMap<>();
		
		hs.put("giri", 101);
		hs.put("aa", 102);
		hs.put("bb", 103);
		hs.put("uu", 104);
		hs.put("v", 104);
		hs.put("y", 104);

		hs.put(null, "1");
//		hs.put(null, null);

		System.out.println(hs.size());
		Set<Entry<String, Integer>> ss = hs.entrySet();

		Iterator<Entry<String, Integer>>  itt = ss.iterator();
		while (itt.hasNext())
		{
			Object o = itt.next();
			Map.Entry<String, Integer> oo=(Map.Entry<String, Integer>)o;
//			hs.put("ram", 1011);
			
//			hs.put("giridhar", 1111);
			String s=oo.getKey();
			Integer s1=oo.getValue();
			System.out.println(s+s1);
		}
	}

}
