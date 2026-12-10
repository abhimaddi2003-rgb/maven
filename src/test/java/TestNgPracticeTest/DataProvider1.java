package TestNgPracticeTest;



import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {

    @DataProvider(name = "getData")
    public Object[][] getData() {
        Object[][] obj = new Object[3][2];
   

       
        obj[0][0] = "abc";
        obj[0][1] = "1";
        obj[1][0] = "bcd";
        obj[1][1] = "2";
        

        return obj;
    }

    @Test(dataProvider = "getData")
    public void loginTest(String username, String password) {
        System.out.println("Testing login with: " + username + " | " + password);
       
    }
}

 
