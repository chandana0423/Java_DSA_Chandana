package com.oops;
import java.util.Stack;
public class stackdemo {
  public static void main(String[] args)
  {
	  Stack<Integer>st=new Stack<>();
	  st.push(10);
	  st.push(20);
	  st.push(30);
	  System.out.println(st);
	  System.out.println("top element of the stack:"+st.peek());
	  System.out.println("removed element:"+st.pop());
	  System.out.println("stack after removal"+st);
	  System.out.println("is stack empty:"+st.isEmpty());
		  
  }
}
