package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	@FindBy(name="username")
	private WebElement username;
	@FindBy(css="input[name='password']")
	private WebElement password;
	//FindBy(xpath="//button[@type='submit']")
	@FindBy(xpath="//button[@type='submit']")
	private WebElement login_button;
	@FindBy(xpath="")
	private WebElement forgot_password;
	//Contructor for loading 
	
	public Login(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement username() {
		return username;
	}
	
	public WebElement password() {
		return password;
	}
	public WebElement login_button () {
		return login_button;
	}
}
