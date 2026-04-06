package java8enhancments;
import java.util.function.Function;
public class Functionaldemo {
	public static void main(String[] args) {
		Function<String,Integer>stringLengthcheck=str->str.length();
		System.out.println(stringLengthcheck.apply("chandana"));
	
       Function<String,String>strCaseConversion=str1->str1.toUpperCase();
       System.out.println(strCaseConversion.apply("Anand"));
       
       //different datatypes
       Function<Integer,Integer>value=num1->num1*2;
       System.out.println(value.apply(18));
       
       
       
       
       Function<Integer,String>tostring=num1->num1.toString();
       System.out.println(tostring.apply(25));
       
       //andThen is used to combine two Functions 
       Function<Integer,String>multiplyandadd=value.andThen(tostring);
       System.out.println(multiplyandadd.apply(12));
       
       
       //compose works in reverse of the apply 
       Function<Integer,String>tostring=num1->num1.toString();
       System.out.println(tostring.apply(25));
       
       //andThen is used to combine two Functions 
       Function<String,Integer>compose=value.andThen(tostring);
       System.out.println(compose.compose("chandana"));

}}
