package DSA;
import java.util.Stack;
public class minelementstack {
	Stack<Integer>stack=new Stack();
	Stack<Integer>minstack=new Stack();
	//push
	public void push(int val)
	{
		stack.push(val);
		if(minstack.isEmpty()||val<=minstack.peek())
		{
			minstack.push(val);
		}
	}
	public void pop()
	{
		if(stack.peek().equals(minstack.peek()))
		{
			minstack.pop();
		}
		stack.pop();
	}
	
	//peek
	public int peek()
	{
		return stack.peek();
	}
	public int getMin()
	{
		return minstack.peek();
	}
	public static void main(String[] args)
	{
		minelementstack m=new minelementstack();
		m.push(5);
		m.push(-2);
		m.push(0);
		m.push(-3);
		System.out.println(m.getMin());
		System.out.println(m.peek());
		m.pop();
		
		System.out.println(m.getMin());
		System.out.println(m.peek());
	}
	
}
