package Threads;
/*as lang package is by default available,we dont need to import the
   Thread Class to use it.
 */
public class threaddemo {
  public static void main(String[] args) {
	  
	  // to print the name of the current thread...
	  System.out.println(Thread.currentThread().getName());
	  //created MyThread object
	  MyThread t=new MyThread();
	  /*started the thread..to execute the run method we need to call start()
	  as run() is inside start() by default */
	  t.start();
	 // after this both main and MyThread are executing....
	  for(int i=1;i<=10;i++) {
		  try {
		    Thread.sleep(500);
		  }
		  catch(InterruptedException e)
		  {
			  e.printStackTrace();
		  }
		  System.out.println("Main->"+i);
	  }
	  
  }
}
