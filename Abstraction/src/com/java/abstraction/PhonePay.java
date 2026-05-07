package com.java.abstraction;

public class PhonePay implements Transaction{
	
	@Override
	public void payment()
	{
		System.out.println("PhonePay");
	}


}
