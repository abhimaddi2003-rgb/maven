package Cmd;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationInfoPage {
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement crea;
	
	@FindBy(name="accountname")
	private WebElement OName;
	
	@FindBy(name="industry")
	private WebElement Ind;
	
	@FindBy(name="accounttype")
	private WebElement Typ;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement save;
	
	@FindBy(id="phone")
	private WebElement ph;
	
	public OrganisationInfoPage (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getCrea() {
		return crea;
	}

	public WebElement getOName() {
		return OName;
	}

	public WebElement getInd() {
		return Ind;
	}

	public WebElement getTyp() {
		return Typ;
	}

	public WebElement getSave() {
		return save;
	}
	public WebElement getph() {
		return ph;
	}
	
	
	

}

