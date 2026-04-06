package Threads;

public class MyRunnable implements Runnable {
	//Runnable is functional interface it has run() method,we neet to override it
    public void run() {
    	for(int i=0;i<=10;i++) {
    		System.out.println("using runnable->"+i);
    	}
    }
}
