package com.oops;

public class bankaccount {
	  private String AccountNumber;
	  private double balance;
      bankaccount(String AccountNumber,double balance)
      {
    	  this.AccountNumber=AccountNumber;
    	  this.balance=balance;
      }
      
      public void deposit(double amount)
      {
    	  if(amount<=0)
    		  throw new InvalidAmountException("Deposit amount must be positive");
    	  else
    		  balance=balance+amount;
      }
      
      public void withdraw(double amount)
      {
    	  if(amount<balance)
    		  throw new InSufficientBalanceException(balance,amount);
    	  else
    	  {
    		  balance=balance-amount;
    		  System.out.println(balance);
    	  }    
    		    
     
      public String getAccountNumber()
      {
    		  return AccountNumber;
      }
      public void setAccountNumber(String AccountNumber)
    	  {
    		  this.AccountNumber=AccountNumber;
    	  }
	public static void main(String[] args) {


	}

}
