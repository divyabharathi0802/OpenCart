package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
//PageObject is the parent class for all classes

public class Base_Page {
	WebDriver driver;

	public  Base_Page(WebDriver driver)
	{
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
}
