package com.oops;
public class Arraylistdemo1 {

	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList();
		al.add("bahubali");
		al.add("devasena");
		al.add("ballala");
		al.add("rajamatha");
		System.out.println(al);
		System.out.println("iterating forward direction");
		ListIterator<String>itr=al.listIterator();
		while(itr.hastNext())
		{
			if(itr.next())
		}

	}

}
