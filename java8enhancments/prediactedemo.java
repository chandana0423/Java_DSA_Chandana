package java8enhancments;
import java.util.function.Predicate;
public class prediactedemo {
   public static void main(String[] args) {
	   
	   /* example 1
	   //boolean test(T t)
	   Predicate<Integer>ispositive=num->num>0;
	   boolean result=ispositive.test(12);
	   System.out.println(result==true?"positive number":"negative number");
   */
   

     Predicate<String>lengthcheck=str->str.length()>5;
     boolean result=lengthcheck.test("chandana");
     System.out.println(result==true?"yes":"no");

	   
 //example3...
   Predicate<String>substrcheck=str->str.contains("dana");
   System.out.println(substrcheck.test("India is good")?"present":"not present");
	

/* example4...
  Predicate<Integer>iseven=num->num%2==0;
  System.out.println(iseven.test(2)?"yes even":"not even");
	   
 */
	   
	   
	   
//COMBINED PREDICATE
Predicate<String>combinedpredicate=lengthcheck.and(substrcheck);
System.out.println(combinedpredicate.test("Chandana")?"length greater than 5 and substring present":"not valid");

	   
}
}
