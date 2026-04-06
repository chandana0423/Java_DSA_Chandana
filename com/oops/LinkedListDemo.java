package com.oops;
import java.util.LinkedList;
public class LinkedListDemo {
		public static void main(String[] args) {
			LinkedList<String> l=new LinkedList<String>();
			l.add("A");
			l.add("B");
			l.add("c");
			l.add("E");
			System.out.print("Before adding D:"+l);
			System.out.println();
			
			l.add(3,"D");
			System.out.print("After adding D:"+l);
			System.out.println();
			
			l.remove(3);
			System.out.print("after removing D:"+l);
			
			//add first
			l.addFirst("start");
		    System.out.println(l);
		    
		    
		    //adding last
		    l.addLast("end");
		    System.out.println(l);
		    
		    
		    //removing the first element
		    l.removeFirst();
		    
		    //removing the last element
		    l.removeLast();
		    
		    
		    
		    //lINKED LIST IMPLEMENTS THE DEQUE CLASS SO IT ALSO THOSE METHOS IN DEQUE
		    //adding element at the end
		    l.offer("F");
		    
		    
		   // to look the element
		    l.peek();
		    
		   System.out.println("poll element:"+l.poll());
		   System.out.print("After poll"+l);
		    
		}
}