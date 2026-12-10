package Cmd;


import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CommandLineTest {

	
    @Test
    public void createOrgTest() throws EncryptedDocumentException, IOException {

      
        FileInputStream propFis = new FileInputStream("C:\\Users\\Dell\\Downloads\\CJD-A1\\JavaPrograms\\TestScript2.txt");
        Properties prop = new Properties();
        prop.load(propFis);

        
        String browser = System.getProperty("browser") != null 
                ? System.getProperty("browser").trim() 
                : prop.getProperty("Browser").trim();

        String url = System.getProperty("url") != null 
                ? System.getProperty("url").trim() 
                : prop.getProperty("URL").trim();

        String username = System.getProperty("username") != null 
                ? System.getProperty("username").trim() 
                : prop.getProperty("username").trim();

        String password = System.getProperty("password") != null 
                ? System.getProperty("password").trim() 
                : prop.getProperty("password").trim();

   
        FileInputStream excelFis = new FileInputStream("src\\test\\resources\\testScriptData.xlsx");
        Workbook wb = WorkbookFactory.create(excelFis);
        Sheet orgSheet = wb.getSheet("org");
        String baseOrgName = orgSheet.getRow(1).getCell(2).toString().trim();
        wb.close();
        excelFis.close();

        String orgName = baseOrgName + new Random().nextInt(1000);

     
        WebDriver driver = null;
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

      
        driver.get(url);
        driver.findElement(By.name("user_name")).sendKeys(username);
        driver.findElement(By.name("user_password")).sendKeys(password);
        driver.findElement(By.id("submitButton")).click();

        driver.findElement(By.linkText("Organizations")).click();
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        driver.findElement(By.name("accountname")).sendKeys(orgName);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        
        String headerText = driver.findElement(By.className("dvHeaderText")).getText();
        if (headerText.contains(orgName)) {
            System.out.println("testcase pass");
        }

        driver.quit();
    }
}