package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class LoginPage extends Base_Page {

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement EmailAdd;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement pwd;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginbut;

	public void setemail(String email)
	{
		EmailAdd.sendKeys(email);
	}
	public void setpwd(String password)
	{
		pwd.sendKeys(password);
	}
	public void clicklogin()
	{
		loginbut.click();	
	}
}
