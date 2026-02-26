package com.javabykiran.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.javabykiran.base.BaseClass;

public class LoginPageTestCases extends BaseClass{

	@Test
	public void testLogin()
	{
		lp.clickLogin();
		login.enterEmail("iranna@gmail.com");
		login.enterPassword("Iranna@123");
		login.clickLigin();
                System.out.println("validate Login Page");
		       System.out.println("Ypur are developed wrong login");
		
		Assert.assertEquals(driver.getTitle(), "Welcome to the dashboard !!");
	}
}
