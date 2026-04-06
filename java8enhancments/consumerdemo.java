package java8enhancments;
import java.util.function.Consumer;
public class consumerdemo {
  public static void main(String[] args) {
	  Consumer<String>printmessage=x->System.out.println(x);
	  printmessage.accept("chandana");
  }
}

/*it represents an operation that takes one input,and returns no result   
meaning it returns void

It is generally used for updating the value or printing the values
*/
