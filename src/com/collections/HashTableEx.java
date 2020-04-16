package com.collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashTableEx
{
	public static void main(String[] args)
	{
		Hashtable<String, Integer> hs = new Hashtable<String, Integer>();
		hs.put("giri", 101);
		hs.put("aa", 102);
		hs.put("bb", 103);
		hs.put("uu", 104);
		hs.put("uu", 104);

		Set<Entry<String, Integer>> hh = hs.entrySet();
		Iterator<Entry<String, Integer>> hq= hh.iterator();
		while(hq.hasNext())
		{
			Entry<String, Integer> es=hq.next();
			System.out.println(es.getKey()+","+es.getValue());
		}

	}
}
