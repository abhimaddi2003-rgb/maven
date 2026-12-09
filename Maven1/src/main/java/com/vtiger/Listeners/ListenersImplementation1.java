package com.vtiger.Listeners;



	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test; 

	import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Log;
import com.comcast.crm.object.HomePage;
import com.comcast.crm.object.OrganizationInfoPage;
import com.vtiger.Organization.UtilityClassObject;

import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.WebDriverUtility;

	
	@Listeners(Listeners.ListnersImplementation1.class)
	public class ListenersImplementation1 {
		@Test

	    public  void CreateOrganisation()throws Throwable {

	        // Create Objects For Utilities
	        FileUtility fLib = new FileUtility();
	        JavaUtility jLib = new JavaUtility();
	        WebDriverUtility wLib = new WebDriverUtility();
	        ActionUtility aLib = new ActionUtility();
	        UtilityClassObject uco=new UtilityClassObject();
	        
	        String propertypath="C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties";
	        String excelpath="C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx";

	     // Read Data From Property File
	        String browser = fLib.getDataFromPropertyFile(propertypath, "browser");
	        String url = fLib.getDataFromPropertyFile(propertypath, "url");
	        String username = fLib.getDataFromPropertyFile(propertypath, "username");
	        String password = fLib.getDataFromPropertyFile(propertypath, "password");

	        // Generate Random Number
	        int randomInt = jLib.randomNumber();

	        // Read Test Data From Excel
	        String OrgName = fLib.getDataFromExcelFile(excelpath, "Orgname", 1, 2) + randomInt;

	        // Launch Browser
	        wLib.launchTheBrowser(browser);

	        WebDriver driver = UtilityClassObject.getDriver();

	        // Navigate To Application
	        wLib.navigateToAppln(url);

	        // Login To Application Using Login POM
	        Log lp = new Log();
	        lp.login(username, password);

	        // Navigate To Organization Using HomePage POM
	        HomePage hp = new HomePage(driver);
	        hp.navigateToOrg();

	        // Click On Create Organization
	        OrganizationInfoPage op = new OrganizationInfoPage(driver);
	        op.navigateToCreate();

	        // Enter Organization Name
	        op.getaccname(OrgName);

	        // Click On Save
	        op.getSave().click();
	        
	        UtilityClassObject.getTest().log(Status.INFO, "inside the script");
	       

	        // Verify Organization Creation
	      //  wLib.visibilityOfElementLocatedExWait("dvHeaderText");

//	        String headerInfo = driver.findElement(
//	                By.xpath("//span[@class='dvHeaderText']")).getText();
	//
//	        if (headerInfo.contains(OrgName)) {
//	            System.out.println(OrgName + " organisation created == PASS");
//	        } else {
//	            System.out.println(OrgName + " organisation is not created == FAIL");
//	        }

	        // Logout From Application Using HomePage POM
	     //   aLib.ActionUtils(driver);
	      //  aLib.mouseHoverElement(hp.getflink());
	//
	      //  WebElement signOut = hp.getsign();
	      //  wLib.elementToClickableExplicitWait(signOut);
	       // aLib.clickElement(signOut);
	        


	        // Close Browser
	        driver.quit();

	    }
	}


