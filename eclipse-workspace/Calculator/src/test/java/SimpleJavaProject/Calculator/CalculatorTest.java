package SimpleJavaProject.Calculator;

import org.junit.Assert;
import org.junit.Test;

public class CalculatorTest {

	@Test	
	public void test()
	{
		Calculator c= new Calculator();
		
				int a=	c.add(20, 30);
				
		Assert.assertEquals(50,a);
		
	}
	

}
