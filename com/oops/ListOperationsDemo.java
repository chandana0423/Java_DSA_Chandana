package com.oops;
import java.util.ArrayList;
public class ListOperationsDemo{
	public static void main(String[] args) {
		ArrayList<String> ar=new ArrayList<String>();
		ar.add("A");
		ar.add("B");
		ar.add("c");
		ar.add("E");
		System.out.print("Before adding D:");
		System.out.print(ar+" ");
		System.out.println();
		
		ar.add(3,"D");
		System.out.print("After adding D:");
		System.out.print(ar+" ");
		System.out.println();
		
		
		System.out.print("after removing D:");
		ar.remove(3);
		System.out.print(ar+" ");
		
	}
	
}
	
	
	
	

