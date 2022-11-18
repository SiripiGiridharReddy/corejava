package com.compositionAggregation;

public class Address {
	String city,state,country, zip, street;    
    // initialize Address using constructor  
    public Address(String street, String city, String state, String zip, String countrys) {    
        this.city = city;    
        this.state = state;    
        this.country = countrys;  
        this.street = street;    
        this.zip = zip;    
    }    
    
}
