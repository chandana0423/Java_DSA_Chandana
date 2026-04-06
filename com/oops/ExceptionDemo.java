package com.oops;
public class ExceptionDemo {

	public static void main(String[] args) {
		
		//Exception handling
		int num1=10;
		int num2=0;
		int division=0;
		/*division=num1/num2;
		//System.out.println(division);
		*/
		//handling here
		try{
			division=num1/num2;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		System.out.println(division);
		System.out.println("Program Exited");

	}

}
