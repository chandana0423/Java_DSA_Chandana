package com.oops;
import java.util.Scanner;
public class arrayleftrotation{
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter size:");
		 int size=sc.nextInt();
		 System.out.println("no of rotations");
		 int rotations=sc.nextInt();
		 int[] arr=new int[size];
		 System.out.println("Array Elements:");
		 for(int i=0;i<size;i++)
		 {
			 arr[i]=sc.nextInt();
		 }
		 for(int i=0;i<rotations;i++)
		 {  
			 
			 int temp=arr[0];
			 for(int j=0;j<size-1;j++)
			 {
			
			   arr[j]=arr[j+1];
		 }
		 arr[size-1]=temp;
		 
			 
		 }
		 System.out.println("array is:");
		 for(int i=0;i<size;i++)
		 {
			 System.out.print(arr[i]+" ");
		 }
		 
	}

}
