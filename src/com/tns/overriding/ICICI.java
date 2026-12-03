package com.tns.overriding;

public class ICICI extends RBI{
	
	public float getRateOfInterest() {
		System.out.println("ICICI Interest");
		return 7.5f;
	}

}
