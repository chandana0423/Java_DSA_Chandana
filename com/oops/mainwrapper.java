package com.oops;
public class mainwrapper {
   public static void main(String[] args)
   {
	   /*IntegerPrinter iprinter=new IntegerPrinter(199);
	   iprinter.print();	
	   
	   DoublePrinter dprinter=new DoublePrinter(12.5);
	   dprinter.print();
	   
       StringPrinter sprinter=new StringPrinter("chandana");
	   sprinter.print();
	 */ 
	   Printer<String> sprinter=new Printer<>("567");
	   sprinter.print();
	   
	   Printer<Integer>iprinter=new Printer<>(5);
	   iprinter.print();
	   
	   Printermultiparameter<Integer,String> mp=new Printermultiparameter<>(10,"hey");
	   mp.print();
   }
}
