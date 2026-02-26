package com.javabykiran.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Initialize{

	@FindBy(id="login-username") private static WebElement txtEmail;
	@FindBy(id="login-password") private static WebElement txtPassword;
	@FindBy(xpath="//button[@name='submit']") private static WebElement btnLogin;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	public void enterEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	public void enterPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	public void clickLigin()
	{
		btnLogin.click();
	}
}
