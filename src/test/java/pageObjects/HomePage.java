package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage{

	
	public HomePage(WebDriver driver)
	{
		super(driver);
		
	}
	
@FindBy(xpath="//span[normalize-space()='My Account']") 
WebElement lnkMyaccount;

@FindBy(xpath="//a[normalize-space()='Register']") 
WebElement lnkRegister;

@FindBy(linkText = "Login")   // Login link added in step5
WebElement linkLogin;

@FindBy(xpath="//input[@placeholder='Search']")  //For Search Product Test
WebElement txtSearchbox;

@FindBy(xpath="//div[@id='search']//button[@type='button']") //For Search Product Test
WebElement btnSearch;

public void clickMyAccount() throws InterruptedException
{
	
	click(lnkMyaccount);
	
}

public void clickRegister()
{
	click(lnkRegister);
}

public void clickLogin()
{
	click(linkLogin);
}

public void enterProductName(String pName)   //For Search Product Test
{
	type(txtSearchbox,pName);
}

public void clickSearch()  //For Search Product Test
{
	click(btnSearch);
}



}
