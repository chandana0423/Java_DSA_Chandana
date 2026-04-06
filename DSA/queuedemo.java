package DSA;
import java.util.*;
public class queuedemo {

	public static void main(String[] args) {
	  Queue<Integer>q=new LinkedList();
	  q.add(24);
	  q.add(23);
	  q.offer(63);
	  q.add(61);
	  q.offer(6);
	  
	  System.out.println("all Elements:"+q);
	  System.out.println(q.peek());
	  //[24,23,63,61,6];
	  
	  System.out.println(q.poll());
	  //[23,63,61,6];
	  
	  System.out.println("fetch Element"+q.remove());
	  
	  System.out.println(q.size());
	  System.out.println(q.isEmpty());
	  
	  
	  
	  
	  
	  
	  
	  
	  

	}

}
