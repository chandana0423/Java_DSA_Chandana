package com.oops;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		String[] arr= {"bahuabali","Ramu","Devasena","kiran"};
		
		//string sorting
		for(int i=0;i<arr.length-1;i++)
		{
			 int first=0;
			 int second=0;
			 for(int j=0;j<arr.length-1-i;j++)
			 {
				  first=arr[j].length();
				 second=arr[j+1].length();
				 if(first>second)
				 {
					 String temp=arr[j];
					 arr[j]=arr[j+1];
					 arr[j+1]=temp;
					 
					 
				 }
		}
		
	}
    System.out.println("After sorting");
    System.out.println(Arrays.toString(arr));
}
}