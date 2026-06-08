package com.collection.map;

import java.util.*;

public class HashMapCollisionDemo {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("FB", "Facebook"); // "FB".hashCode() == "Ea".hashCode()
        map.put("Ea", "EA Games");

        System.out.println(map.get("FB").hashCode()); // Facebook
        System.out.println(map.get("Ea").hashCode()); // EA Games
    }
}

