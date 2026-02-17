package testng;

import org.testng.annotations.Test;

public class TestNgdemo1 {
	

@Test
public void hello() {
		System.out.println("hello..");
		greet();
}
public void greet() {
	System.out.println("hiii..");
}
}
