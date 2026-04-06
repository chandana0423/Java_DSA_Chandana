package com.oops;

public class Printermultiparameter<T,U> {
	T value1;
	U value2;
	Printermultiparameter(T value1,U value2)
	{
		this.value1=value1;
		this.value2=value2;
	}
	public void print()
	{
		System.out.println(value1);
		System.out.println(value2);
}
}
