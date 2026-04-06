package java8;
@FunctionalInterface
interface functionalinterface1 {
	public void abstractMethod();
	/*public void abstractmethod2(); if we insert this line it will give error
	because in functional interface only one abstract method is allowed...if we
	didnot mention it wont give us warning */
	
	default void defaultmethod1(){
		System.out.println("default method 1 body");
	}
	default void defaultmethod2() {
		System.out.println("default method 1 body");
	}
	
	public static void staticmethod1() {
		System.out.println("static method 1 body");
	}
	public static void staticmethod2(){
		System.out.println("static method 2 body");
	}

}
