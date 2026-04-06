package com.oops;
import java.util.Scanner;
public class arrayrightrotation {
  public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter elements:");
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("enter no of rotations");
		int rotations=sc.nextInt();
		System.out.println("before rotating");
		for(int i=0;i<size;i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		
		
		//right rotation
		for(int i=0;i<rotations;i++)
		{
			int temp=arr[size-1];
			for(int j=size-1;j>0;j--)
			{
				arr[j+1]=arr[j];
				
			}
			arr[0]=temp;
		}
		
		for(int i=0;i<size;i++)
		{
			System.out.print(arr[i]+" ");
		}
			

	}

}
