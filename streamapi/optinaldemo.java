package streamapi;
public class optinaldemo {
  /* 1.Optional<T> is a(class)container which may or may not  hold a non-null value
     2.It is a box which either have something inside or empty
     
     3.Optional is introduced to avoid NullPointerException
     
     4.without Optional,if a method returns null we must manually check with if condition
     if(obj!=null){
       perform something
       }
     
    5. with optional it is safe to represent null values
    6.different ways to Optional
    1.To create an empty optional object Optional.empty()
    2.To create an Optional with an object which contains a value Optional.of(obj);
    3.To create an optional which may hold null Optinal.ofNullable(obj);
    
    
    Methods of Optional
    1.ToCheck if an object is null or not
     ifPresent()-returns boolean true if object exists ,returns false if not
     
     2.To get the value
     get()-returns boolean true but throws exception if it is empty
     orElse(default value)-
     
    
     
   */
	public static void main(String[] args) {
	String mystring=null;
	System.out.println(mystring.toUpperCase());
	
}}
