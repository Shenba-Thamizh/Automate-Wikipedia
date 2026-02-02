
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.wikipedia.org");
        System.out.println("end Test case: testCase01");

        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("wikipedia")){
            System.out.println("Test Case Pass: The URL contains the wikipedia word");
        }else{
            System.out.println("Test Case Fail: The URL does not contains the wikipedia word");
        }
    }

    public void testCase02(){
        driver.get("https://www.wikipedia.org");

        WebElement headerText = driver.findElement(By.xpath("//*[@id='www-wikipedia-org']/main/div[1]/h1/span"));

        if(headerText.getText().equalsIgnoreCase("Wikipedia")){
            System.out.println("Test Case Pass: The header contains the wikipedia word");
        }else{
            System.out.println("Test Case Fail: The header does not contains the wikipedia word");
        }

        WebElement termsOfUse = driver.findElement(By.xpath("//*[@id='www-wikipedia-org']/footer/p/small[2]/a"));

        if(termsOfUse.getText().equalsIgnoreCase("Terms of Use")){
            System.out.println("Test Case Pass: The footer contains the terms of use word");
        }else{
            System.out.println("Test Case Fail: The footer does not ontains the terms of use word");
        }

        WebElement privacyPolicy = driver.findElement(By.xpath("//*[@id='www-wikipedia-org']/footer/p/small[3]/a"));

        if(privacyPolicy.getText().equalsIgnoreCase("Privacy Policy")){
            System.out.println("Test Case Pass: The footer contains the privacy policy word");
        }else{
            System.out.println("Test Case Fail: The footer does not contains the privacy policy word");
        }

    }

    public void testCase03(){

        driver.get("https://www.wikipedia.org");

        WebElement searchBar = driver.findElement(By.id("searchInput"));

        searchBar.sendKeys("apple");

        WebElement appleInc = driver.findElement(By.xpath("//*[@id='typeahead-suggestions']/div/a[2]/div[1]/p"));

        appleInc.click();

        List<WebElement> foundersList = driver.findElements(By.xpath("//*[@id='mw-content-text']/div[1]/table[1]/tbody/tr[9]/td/div/ul/li/a"));

        boolean flag = false;

        for (WebElement founderElement : foundersList) {
            String founderName = founderElement.getText();
            if(founderName.contains("Steve Jobs")){
                flag = true;
                break;
            }
            
        }
        if(flag){
            System.out.println("Test Case Pass: Steve Jobs Present in a list");
        }else{
            System.out.println("Test Case Fail: Steve Jobs not Present in a list");
        }
    }

    public void testCase04(){

        driver.get("https://www.wikipedia.org");

        WebElement searchBar = driver.findElement(By.id("searchInput"));
        searchBar.sendKeys("microsoft");

        WebElement microsoft = driver.findElement(By.xpath("//a[@href='https://en.wikipedia.org/wiki/Microsoft']"));
        microsoft.click();

        List<WebElement> foundersListElement = driver.findElements(By.xpath("//*[@id='mw-content-text']/div[1]/table[1]/tbody/tr[9]/td/div/ul/li/a"));

        

        for (WebElement founderElement : foundersListElement) {

            String founderName = founderElement.getText();
            if(founderName.equals("Bill Gates")){
                System.out.println("Test Case Pass: Bill Gates Present in a list");
                founderElement.click();
                String currentUrl = driver.getCurrentUrl();

                if(currentUrl.contains("Bill_Gates")){
                    System.out.println("Test Case Pass: The URL contains the Bill Gates");
                }else{
                    System.out.println("Test Case Fail: The URL does not contains the Bill Gates");
                }
                
                break;
            }
            
        }
        




    }

    public void testCase05(){

        driver.get("https://en.wikipedia.org/");

        WebElement mainMenu = driver.findElement(By.xpath("//*[@id='vector-main-menu-dropdown-checkbox']"));
        mainMenu.click();

        WebElement aboutWiki = driver.findElement(By.xpath("//*[@id='n-aboutsite']/a/span"));
        aboutWiki.click();

        String currentURL = driver.getCurrentUrl();
        
        if(currentURL.contains("About")){
            System.out.println("Test Case Pass: The URL contains the word About");
        }
            else{
                System.out.println("Test Case Pass: The URL does not contains the word About");
            }

        
       
    }

}

