package com.oops;
import  java.util.ArrayDeque;
import java.util.Deque;

public class arraydeque {
   /*arraylist is a  class which implements deque interface...
	deque means double queue
	Deque allows insertion and deletion from both ends
	it can behave like stack and queue */
	
	public static void main(String[] args)
	{
		Deque<Integer>deque=new ArrayDeque<>();
		//adding at rear(back) end
		deque.addLast(1);
		deque.addLast(2);
		deque.addLast(3);
		
		System.out.println("Deque elemets:"+deque);
		//removing happens at the front end
		System.out.println("Removed FIFO  "+deque.removeFirst());
		System.out.println("after removal"+deque);
		
		System.out.println("deque stack style");
		System.out.println(deque);
		
		//pop(remove) the front element
        System.out.println(deque.poll());
        
        //both ends operations
        deque.addFirst(99);
        deque.addLast(88);
        System.out.println("First element:"+deque.peekFirst());
        System.out.println("LastElement:"+deque.peekLast());
        
	}
} 

