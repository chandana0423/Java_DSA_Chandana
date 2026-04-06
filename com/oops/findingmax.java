package com.oops;
public class findingmax {
		public static int findmax(int[] arr)
		{
			if(arr.length==0 || arr==null)
			{
				System.out.println("the maximum element is"+0);
			}
			int max=0;
			for(int i=0;i<arr.length;i++)
			{
				if(arr[i]>max)
				{
					max=arr[i];
				}
			}
			return max;
		}
		public static void main(String[] args) {
			int arr[]= {};
			System.out.println(findingmax.findmax(arr));
		    
                
	}

}
