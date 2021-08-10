package com.hcl.atma.accentr;

public class PalindromeExample{  
	 public static void main(String args[]){  
		  int r,sum=0,temp;    
		  int n=454;//It is the number variable to be checked for palindrome  
		  
		  temp=n;    
		  while(n>0){    
		   r=n%10;  //getting remainder  
		   sum=(sum*10)+r;    
		   n=n/10;    
		  }    
		  if(temp==sum)    
		   System.out.println("palindrome number ");    
		  else    
		   System.out.println("not palindrome");    
		 //check the string as palindrom or not
		  isPalindromeCheck("weewre");
		}

	private static void isPalindromeCheck(String string) {
		
		StringBuilder sb=new StringBuilder(string);
		String string2 = sb.reverse().toString();

		if(string2.equals(string)) {
			System.out.println("Given string is palindrome");
		}else {
			System.out.println("Given string is not palindrome");
			
		}
	}  
	 
}