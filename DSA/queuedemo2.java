package DSA;
import java.util.Queue;
import java.util.LinkedList;
public class queuedemo2 
{
	public static void main(String[] args)
	{
		Queue<Integer> q=new LinkedList<>();
		q.add(100);
		q.add(200);
		q.add(343);
		System.out.println("Queue"+q);
	}
	   //peek()
	   System.out.println("front elememt of the queue"+q.peek());
	   
	   //using deque removing
	    System.out.println(q.deque());
	   
	   
	   
	   

}
