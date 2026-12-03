package com.tns.methodoverloading;

public class MethodOverloadingDemo {

	public static void main(String[] args) {
		System.out.println("the addition of 2 integer "+ MethodOverloading.addition(5, 8));
		System.out.println("the addition of 2 Floating num "+ MethodOverloading.addition(5.5F,8.9F));
		System.out.println("the addition of 2 Sting "+ MethodOverloading.addition("Hello","World"));
		System.out.println("the addition of int & float "+ MethodOverloading.addition(5,8.9f));
	
	}

}
