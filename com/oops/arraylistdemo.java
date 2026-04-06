package com.oops;

public class arraylistdemo {

		public static int findit(int[] arr)
		{
			if(arr.length==0 || arr==null)
			{
				System.out.println("array is empty");
				return 0;
			}
			int sum=0;
			for(int num:arr) {
			 
					sum=sum+num;
			}
			return sum;
			}
		
		
		
		
		 public static void main(String[] args)
		 {
			 int[] arr= {};
			 // or int[]arr={1,2,3,4};
			 System.out.println(arraylistdemo.findit(arr));
	
}
		

	}

