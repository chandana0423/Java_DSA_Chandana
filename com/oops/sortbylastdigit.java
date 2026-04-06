package com.oops;

public class sortbylastdigit {
   public static void main(String[] args)
   {
	   int arr[]= {23,89,17,36,25,11};
	   int n=arr.length;
	   for(int i=0;i<n-1;i++)
	   {
		   int firstdigit=0;
		   int seconddigit=0;
		   for(int j=0;j<n-i-1;j++)c
		   {
			   firstdigit=arr[j]%10;
			   seconddigit=arr[j+1]%10;
			   if(firstdigit>seconddigit)
			   {
				   int temp=arr[j];
				   arr[j]=arr[j+1];
				   arr[j+1]=temp;
			   }
		   }
	   }
	   System.out.println("After sorting");
	   for(int i=0;i<arr.length;i++)
	   {
		   System.out.print(arr[i]+" ");
	   }
		   
   }
}
   
