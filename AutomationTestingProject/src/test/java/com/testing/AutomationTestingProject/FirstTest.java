package com.testing.AutomationTestingProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class FirstTest {
	
	public static void main(String[] args) throws InterruptedException {
		
		//Launch Chrome Browser
		WebDriver driver = new ChromeDriver();
		
		//Open SauceDemo Website
		driver.get("https://www.saucedemo.com");
		
		//Maximize Browser window
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//Enter Username
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		//Enter password
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		//click login button
		driver.findElement(By.id("login-button")).click();
		
		Thread.sleep(3000);
		
		//add product to cart
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		
		Thread.sleep(3000);
		
		//Open cart
		driver.findElement(By.className("shopping_cart_link")).click();
		
		Thread.sleep(3000);
		
		//remove product from cart
		driver.findElement(By.id("remove-sauce-labs-backpack")).click();
		
		
		Thread.sleep(2000);
		
		//continue shopping
		driver.findElement(By.id("continue-shopping")).click();
		
		
		Thread.sleep(3000);
		
		//open menu
		driver.findElement(By.id("react-burger-menu-btn")).click();
		
		
		Thread.sleep(3000);
		
		//logout
		driver.findElement(By.id("logout_sidebar_link")).click();
		
		Thread.sleep(2000);
		
		//close browser
		driver.quit();
	}
}
