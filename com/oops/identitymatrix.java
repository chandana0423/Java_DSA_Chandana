package com.oops;
import java.util.Scanner;
public class identitymatrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the rows:");
		int rows=sc.nextInt();
		System.out.println("enter the cols:");
		int cols=sc.nextInt();
		System.out.println("enter the elements");
		int[][]arr=new int[rows][cols];
		for(int i=0;i<rows;i++)
		{
		  for(int j=0;j<cols;j++)
		  {
			  arr[i][j]=sc.nextInt();
		  }
		}
		//printing
		for(int i=0;i<rows;i++)
		{
		  for(int j=0;j<cols;j++)
		  {
			  System.out.print(arr[i][j]+" ");
		  }
		  System.out.println();
		}
		
		boolean result=true;
		//checking identity matrix
		for(int i=0;i<rows;i++)
		{
			for(int j=0;j<cols;j++)
			{
				if(i==j)
				{
					if(arr[i][j]==1)
					{
						
					}
					else {
						result=false;
						break;
					}
				}
				else {
					if(arr[i][j]==0)
					{
						
					}
					else {
						result=false;
						break;
					}
				}
			}
		}
		if(result==false)
		     System.out.println("not an identity matrix");
		else
			System.out.println("identity matrix");
		
	}

}
