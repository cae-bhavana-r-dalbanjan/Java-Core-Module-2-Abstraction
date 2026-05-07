package com.java.abstraction;

public class Paytm implements Transaction{
	
	@Override
	public void payment()
	{
		System.out.println("Paytm");
	}


}
