package com.example.Exception;

class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException (String message) {
		super(message);
	}
}
class BankAccount{
	double balance=500000;
	void withdraw(double amount) throws InsufficientBalanceException{
		if(balance<amount) {
			throw new InsufficientBalanceException("less balance");
		}
		balance-=amount;
		System.out.println(balance+ "withdraw successfull");
	}
	
}
public class Customexception {

	public static void main(String[] args) throws InsufficientBalanceException{
		// TODO Auto-generated method stub
		BankAccount acc=new BankAccount();
		acc.withdraw(7000);
		acc.withdraw(700000);
	}

}
