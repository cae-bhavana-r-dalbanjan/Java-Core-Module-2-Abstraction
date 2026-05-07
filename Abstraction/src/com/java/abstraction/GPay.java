package com.java.abstraction;

public class GPay implements Transaction {
	
	@Override
	public void payment()
	{
		System.out.println("Gpay");
	}

}
