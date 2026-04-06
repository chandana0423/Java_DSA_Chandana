/* thread is the flow of the execution
 * default thread is the main thread...which is created by JVM
 */



package collections;

public class Demo{
   public static void main(String[] args) {
	   System.out.println("main started");
	   meth1();
	   System.out.println("main exited");
	   
   }
   public static void meth3(){
	   System.out.println("Meth3 started");
	   System.out.println("Meth3 exited");
   }
   public static void meth2() {
	   System.out.println("Meth2 started");
	   meth3();
	   System.out.println("Meth2 exited");
   }
   public static void meth1() {
	   System.out.println("Meth1 started");
	   meth2();
	   System.out.println("Meth1 exited");
   }
}    
