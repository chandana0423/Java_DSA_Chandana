package DSA;
import java.util.Stack;
public class texteditor{
   Stack<String>stack=new Stack<>();
   //type-method to type text
    String text="";
      public void type(String str)
      {
    	  text=text+str;
    	  stack.push(text);
    	  System.out.println();
    	  System.out.println("typed:"+text);
    	  
    	  
      }
      public void undo()
      {
    	  if(!stack.isEmpty()) {
    		  stack.pop();                 //remove last element
    	      if {
    		  text=stack.peek();
    	  }
    	  else {
    		  text="";
      }
      }
      }
      System.out.println(after undo operation:"+text);

     public static void main(String[] args)
     {
    	texteditor editor=new texteditor();
    	editor.type("A");
    	editor.type("B");
    	editor.type("C");
    	editor.undo();
    	editor.undo();
    	System.out.println("after undo"+editor);
     }
}
