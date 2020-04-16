package com.logical;

public class Reverse {
	public static void main(String[] args) {
	    // Using treditonal approach
		String string1="";
		System.out.println(string1.length());
		
		
		String string="Girii";
		System.out.println(string.length());
		
	    String result="";
	    for (int i=string.length()-1; i>=0; i--) {
	        result = result + string.charAt(i);
	    }
	    System.out.println(result);

}
}
