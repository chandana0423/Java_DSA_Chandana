package com.oops;
import java.util.Deque;
import java.util.ArrayDeque;
public class Undoredo {
  public static void  main(String[] args)
  {
	  Deque<String> undostack=new ArrayDeque<>();
	  Deque<String>redostack=new ArrayDeque<>();
	  undostack.push("Type A");
	  undostack.push("Type B");
	  undostack.push("Type C");
	  
	  System.out.println("undo Stack"+undostack);
	  //undo operation
	  String action=undostack.pop();
	  redostack.push(action);
	  
	  System.out.println("After undo"+undostack);
	  
	  //re do operation
	    action=redostack.pop();
	    undostack.push(action);
	    System.out.println("After redo operation:"+undostack);
	  
  }
}
