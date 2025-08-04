package com.tnsif.exceptionhandling;

public class Test {
	try {
		System.out.println("welcome");
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
	finally {
		System.out.println("hello world");
	}
}


}
