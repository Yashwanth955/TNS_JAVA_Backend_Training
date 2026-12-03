package com.tns.overriding;

public class SBI extends RBI {
	public float getRateOfInterest() {
		System.out.println("SBI Interest");
		return 6.8f;
	}

}
