package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class HardAssertion {
	@Test
	public void main1() {
//		String expected_Url = "https://demowebshop.tricentis.com/";
//		String actual_Url="https://demowebshop.tricentis.com/";
//        assertEquals(expected_Url, actual_Url,"Both url is not same");		
//        System.out.println("both data is same");
//		//assertNotEquals(actual_Url, expected_Url,"Both url is same ");
//        //System.out.println("Both url is not same ");
//        int a=10;
//        int b=1;
//       // assertTrue(a==b,"a and b value is not same");
//        //System.out.println("a and b value is same ");
//        assertFalse(a==b,"a and b value is same ");
//        System.out.println("a and b value is not same");
		
		String str=null;
		String str1="Data";
		assertNull(str,"str contains not null");
		System.out.println("str contains null");
		assertNotNull(str1,"str contains null");
		System.out.println("str contains data");
		
        
	}

}
