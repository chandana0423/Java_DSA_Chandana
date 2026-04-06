package DSA;
import java.util.Stack;
import java.util.Scanner;
public class stackdemo {

	public static void main(String[] args) {
		Stack<Integer>st=new Stack<>();
		st.push(78);
		st.push(19);
		st.push(63);
		st.push(82);
		st.push(25);
		st.push(84);
		
		//knowing size
		System.out.println(st.size());
		System.out.println(st.peek());
		System.out.println(st.pop());
		System.out.println(st.search(82));
		System.out.println("find is empty or not:"+st.isEmpty());
		
	}

}
