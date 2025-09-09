package com.app;
import java.util.*;
public class Add {
	
	Scanner sc = new Scanner(System.in);
	
	public void add()
	{
		System.out.println("Enter first number");
		int n1 = sc.nextInt();
		
		System.out.println("Enter Second number");
		int n2 = sc.nextInt();
		
		int n3 = n1 + n2;
		System.out.println("additions : "+n3);
	}

	public void sub()
	{
		System.out.println("Enter first number");
		int n1 = sc.nextInt();
		
		System.out.println("Enter Second number");
		int n2 = sc.nextInt();
		
		int n3 = n1 - n2;
		System.out.println("Sub : "+n3);
	}

}
