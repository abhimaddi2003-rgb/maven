package Cmd;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement img;
	
	@FindBy(name="lastname")
	private WebElement LName;
	
	@FindBy(name="mobile")
	private WebElement Mob;
	
	@FindBy(name="support_start_date")
	private WebElement supst;
	
	@FindBy(name="support_end_date")
	private WebElement supen;
	
	public ContactPage (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getImg() {
		return img;
	}

	public WebElement getLName() {
		return LName;
	}

	public WebElement getMob() {
		return Mob;
	}

	public WebElement getSupst() {
		return supst;
	}

	public WebElement getSupen() {
		return supen;
	}
	
	

}


