package com.collections;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;

public class LinkedHashMapEx 
{
	public static void main(String[] args)
	{
		LinkedHashMap<String,Integer> hs=new LinkedHashMap<String, Integer>();
		hs.put("giri", 101);
		hs.put("aa", 102);
		hs.put("bb", 103);
		hs.put("uu", 104);
		hs.put("uu", 105);
		hs.put(null	, null);
		hs.put(null	, null);
		hs.put(null	, null);
		Set<String> ss=hs.keySet();//get all keys
		System.out.println(ss);
		Collection<Integer> ii=hs.values();//get all values
		System.out.println(ii);
		Set<Entry<String,Integer>> sh=hs.entrySet();
		System.out.println(sh);
		
	}

}
