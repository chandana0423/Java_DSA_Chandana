package java8enhancments;
import java.util.Random;
import java.util.function.Supplier;
public class SupplierDemo {
   public static void main(String[] args) {
	   Supplier<Integer>randomnum=()->new Random().nextInt(100);
	   System.out.println("Random Number beiween 0-100:"+randomnum.get());
   }
}
