package VtigerBaseClassUtility;

	import java.io.IOException;
	import java.sql.SQLException;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;

	import GenericUtility.JavaUtility;
	import GenericUtility.ExcelUtility;
	import GenericUtility.FileUtility;
	import GenericUtility.WebDriverUtility;
	import com.comcast.crm.object.HomePage;
	import com.comcast.crm.object.LoginPage;
	import com.vtiger.Organization.UtilityClassObject;

	public class BaseClass {

		public WebDriver driver = null;
		//public DatabaseUtility dlib = new DatabaseUtility();
		public FileUtility flib = new FileUtility();
		public WebDriverUtility wlib = new WebDriverUtility();
		public ExcelUtility elib = new ExcelUtility();
		
		
		@BeforeSuite
		public void configureBS() throws SQLException {
			
			//dlib.conectToDatabase();
			System.out.println("---------CONNECTED TO DB---------");
		}
		
		@BeforeClass
		public void configureBC() throws Throwable {
			
			String browser = flib.getDataFromPropertiesFile("browser");
			String url = flib.getDataFromPropertiesFile("url");
			if(browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			
			else if(browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
			
			else if(browser.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			
			else {
				driver = new ChromeDriver();
			}
		
			UtilityClassObject.setDriver(driver);
			UtilityClassObject.getDriver().get(url);
			System.out.println("------Launched and Navigated to Application------");

		}
		
		@BeforeMethod
		public void configureBM() throws IOException {
			
		//	String username = flib.getDataFromPropertiesFile("username");
		//	String password = flib.getDataFromPropertiesFile("password");
			LoginPage lp = new LoginPage(driver);
			//lp.loginToApp(driver, username, password);
			System.out.println("-----Logged in Successfully to Application-----");

		}
		
		@AfterMethod
		public void configureAM() {

			HomePage hp = new HomePage(driver);
		//	hp.logout();
			System.out.println("AFTER METHOD");

		}
		
		@AfterClass
		public void configureAC() {

			driver.quit();
			System.out.println("-------Close the Browser-------");

		}
		
		@AfterSuite
		public void configureAS() throws SQLException {

			//dlib.closeDataBase();
			System.out.println("----------Disconnect to Database-------");

		}
		
	}

