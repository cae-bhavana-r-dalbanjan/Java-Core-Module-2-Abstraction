package com.java.abstraction;

public class JavaApp {
	
	public static void execution()
	{
		Transaction t1 = new GPay();
		t1.payment();
		Transaction t2 = new PhonePay();
		t2.payment();
		Transaction t3 = new Paytm();
		t3.payment();
	}

}
