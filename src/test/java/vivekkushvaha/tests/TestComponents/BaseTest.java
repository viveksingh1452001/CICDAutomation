package vivekkushvaha.tests.TestComponents;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeOptions;
import vivekkushvaha.AbstractComponents.Pages.LoginPage;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {
    public WebDriver driver;
    public LoginPage login;

    public WebDriver initDriver() throws IOException {
        Properties props = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/GlobalObject.properties");
        props.load(fis);
        String BrowserName = System.getProperty("browser")!=null ? System.getProperty("browser") : props.getProperty("Browser");
        if(BrowserName.contains("chrome")){
            ChromeOptions options = new ChromeOptions();
            if(BrowserName.contains("headless")){
                options.addArguments("--headless");
            }
            driver= new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));
        }
        else if(BrowserName.equalsIgnoreCase("firefox")){
            driver=new FirefoxDriver();
        }
        String link = props.getProperty("LoginPage");
        System.out.println(link);
        driver.get(link);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.manage().window().maximize();
        return driver;
    }

    public List<HashMap<String,String>> getJsonToMap(String filePath) throws IOException {
        String jsonContent = FileUtils.readFileToString(new File(filePath));
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>>data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {
        });
        return data;
    }

    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot)driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir")+"/reports/"+testCaseName+".png");
        FileUtils.copyFile(source,dest);
        return testCaseName+".png";
    }

   @BeforeMethod(alwaysRun = true)
    public void landingPage() throws IOException {
       System.out.println("BeforeMethod Started");
        driver=initDriver();
        login = new LoginPage(driver);

    }

   // @AfterMethod
    public void tearDown(){
        if(driver!=null)
          driver.quit();
    }

}
