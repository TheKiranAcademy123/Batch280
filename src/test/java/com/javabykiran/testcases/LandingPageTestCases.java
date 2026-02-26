package com.javabykiran.testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.javabykiran.base.BaseClass;

public class LandingPageTestCases extends BaseClass{
	
	@Test(dataProvider = "td", enabled = false)
	public void searchproduct(String product,String isValid)	
	{
    
      lp.serachOurStore(product);
      lp.clickSearchButton();
      
      if(isValid.equals("1"))
      {
    	  Assert.assertEquals(lp.validProduct(), "Search results");
      }else if(isValid.equals("2"))
      {
    	  Assert.assertEquals(lp.InValidProduct(), "No products found.");
      }
	}
	
	@DataProvider(name="td",indices = 0)
	public String[][] testData()
	{
		 String data[][]= {{"laptop","1"},{"rocket","2"},{"gmail.com","2"},{"12345","2"}};
		 return data;
	}
}
