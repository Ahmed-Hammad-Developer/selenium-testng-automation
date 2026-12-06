package SelenuimLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		// sibling to sibling and child to parent traverse 
		// XPath axes allow you to navigate from one element to related elements in the page’s HTML structure—for example, from an element to its parent, child, ancestor, or sibling.
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText()); //This shows how XPath sibling axes can locate an element without relying on the parent’s dynamic ID
		// Note Q) How do you traverse in differnt ways. Note this exist only in xpath but css selector faster than it
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText());

	}

}
