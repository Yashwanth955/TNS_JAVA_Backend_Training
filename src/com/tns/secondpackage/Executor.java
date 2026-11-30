package com.tns.secondpackage;
import com.tns.firstpackage.Base;

public class Executor {
	public static void main(String[] args) {
	Base b2 = new Base();
	
	b2.methodDefault();
	b2.methodProtected();
	b2.methodPrivate();
	b2.methodPublic();
	
	
	}
}
