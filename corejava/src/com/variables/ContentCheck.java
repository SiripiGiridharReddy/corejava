package com.variables;
import java.util.Scanner;


public class ContentCheck
{
//	int totalcontent=1000;
	
	public void calculate(int jj)
	{
		ContentCheck c=new ContentCheck();
		
//		System.out.println(-jj+c.x+"ml");
//		System.out.println("wastage:"+totalcontent+"ml");
		
	}
	
public static void main(String[] args)
{
	System.out.println("enter total content");
	Scanner s1=new Scanner(System.in);
	int x=s1.nextInt();
	Scanner s=new Scanner(System.in);
//	System.out.println("total content:"+c.totalcontent);
	System.out.println("enter remaining content");
	int j=s.nextInt();
	int z=x-j;
	System.out.println("wastage:"+z);
}
}
