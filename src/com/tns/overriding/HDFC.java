package com.tns.overriding;

public class HDFC extends RBI {

	public float getRateOfInterest() {
		System.out.println("HDFC Interest");
		return 8.0f;
	}

}
