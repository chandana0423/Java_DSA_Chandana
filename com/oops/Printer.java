package com.oops;

public class Printer<T>{
	T value;
	Printer(T value)
	{
		this.value=value;

}
	public void print()
	{
		System.out.println(value);
	}
}
