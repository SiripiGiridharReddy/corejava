package com.optional;
 
import java.util.Optional;
 
public class OptionalExamples {
 
    public static void main(String[] args) {
        String name = null;
        Optional<String> value = Optional.ofNullable(name);
        
        System.out.println("Is present====:       " + value.isPresent());
        if (value.isPresent()) {
            System.out.println("Current value===: " + value.get());
        }
 
        value = Optional.ofNullable("Monika");
        System.out.println("Is present: " + value.isPresent());
        if (value.isPresent()) {
            System.out.println("Current value: " + value.get());
        }
    }
}