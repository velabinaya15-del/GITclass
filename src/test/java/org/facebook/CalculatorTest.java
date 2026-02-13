package org.facebook;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import junit.framework.Assert;

public class CalculatorTest {
	
	Calculator1 C;
	
	@Before
	
	public void before() {

		
		C = new Calculator1();
	}
	
	@Test
	
	public void add() {
		System.out.println("Addition");
		Assert.assertEquals( 10,C.add(5, 5));
	}
	
	@Test
	
	public void sub() {
		System.out.println("Subtraction");
		Assert.assertEquals(2,C.sub(8, 6));
	}
	
	@Test
	
    public void mul() {
	   System.out.println("Multiplication");	
	   Assert.assertEquals(20, C.mul(2, 10));
	   
	   }
	
	@Test
	
	public void div() {
		System.out.println("Divison");
		Assert.assertEquals(5, C.div(10, 2));
	}

    @After
    
    public void after() {
    	
    	System.out.println("Test cases Running Succesfully");
    }

}