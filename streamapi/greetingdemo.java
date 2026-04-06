package streamapi;
public class greetingdemo {
	void greet(String name)
    {
   	 System.out.println(name+"have a good day");
    }
	static void  greetperson(String name) {
		 System.out.println(name+"hava a nice day");
	}
   public static void main(String[] args) {
	  //using lamda expression
	   Greeting mygreeting=(n)->System.out.println("hello");
	   mygreeting.sayHello("Raj");
	   
    
	   greetingdemo d=new greetingdemo();
	   Greeting mygreeting1=d::greet;      //::   method references
	   
	   //static method
	   Greeting mygreeting2=greetingdemo::greetperson;
	   mygreeting2.sayHello("Prasanth"));
   }
   
   
   
}
