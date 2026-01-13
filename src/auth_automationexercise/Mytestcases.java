package auth_automationexercise;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mytestcases {
	WebDriver driver = new ChromeDriver();
	String thewebsite = "https://automationexercise.com/";
	String SignUpPage = "https://automationexercise.com/login";
	String LogInPage = "https://automationexercise.com/logi";
	String DeleteAccountPage = "https://automationexercise.com/delete_account";
	String TheNameOfTheUser = "baraaq";
	String ThePasswordOfTheUser = "123456!";
	Random rand = new Random();
	int randomNumberOfTheEmail= rand.nextInt(54636478);
	String TheEmailOfTheUser= TheNameOfTheUser+randomNumberOfTheEmail+"@gmail.com";
    String TheFirstNameOfTheUser = "Baraa";	
    String TheLastNameOfTheUser = "Hussien";
    String TheCompanyOfTheUser = "Jordan";
    String TheAddressOfTheUser = "Amman";
    String TheAddress2OfTheUser = "st.hassan bni hassan";
    String TheStateOfTheUser = "California";
    String TheCityOfTheUser = "Los Angeles";
    String TheZipCodeOfTheUser = "90001";
    String TheMobileNumberOfTheUser = "(323)555-0198";
	
	
	
	
	@BeforeTest
	public void setup() {
		
		driver.get(thewebsite);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
	}
	
	@Test (priority= 1)
	public void signup() {
		
		driver.navigate().to(SignUpPage);
		
		WebElement NameInput = driver.findElement(By.name("name"));
		NameInput.sendKeys("baraa");
		
		WebElement EmailInput = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
		EmailInput.sendKeys(TheEmailOfTheUser);
		
		WebElement SignUpButton = driver.findElement(By.xpath("//button[@data-qa='signup-button']"));
		SignUpButton.click();
		
		WebElement Gender2Input = driver.findElement(By.id("id_gender2"));
		Gender2Input.click();
		
		WebElement PasswordInputfield = driver.findElement(By.id("password"));
		PasswordInputfield.sendKeys(ThePasswordOfTheUser);
		
		WebElement DaySelectfield = driver.findElement(By.id("days"));
		int RandomDay = rand.nextInt(1, 29);
		String DayAsString = Integer.toString(RandomDay);
		DaySelectfield.sendKeys(DayAsString);
		
		
		WebElement MonthSelect = driver.findElement(By.id("months"));
		Select MySelector = new Select(MonthSelect);
		MySelector.selectByIndex(1);
		
		WebElement yearselectfield = driver.findElement(By.id("years"));
		int RandomYear = rand.nextInt(1990, 2020);
		String YearAsString = Integer.toString(RandomYear);
		yearselectfield.sendKeys(YearAsString);
		
		
		WebElement ReceiveInput = driver.findElement(By.id("optin"));
		ReceiveInput.click();
		
		WebElement FirstNameInput = driver.findElement(By.id("first_name"));
		FirstNameInput.sendKeys(TheFirstNameOfTheUser);
		
		WebElement LastNameInput = driver.findElement(By.id("last_name"));
		LastNameInput.sendKeys(TheLastNameOfTheUser);
		
		WebElement CompanyInput = driver.findElement(By.id("company"));
		CompanyInput.sendKeys(TheCompanyOfTheUser);
		
		WebElement AddressInput = driver.findElement(By.id("address1"));
		AddressInput.sendKeys(TheAddressOfTheUser);
		
		WebElement Address2Input = driver.findElement(By.id("address2"));
		Address2Input.sendKeys(TheAddress2OfTheUser);
		
		WebElement CountrySelect = driver.findElement(By.id("country"));
		Select mySelector = new Select(CountrySelect);
		mySelector.selectByIndex(1);
		
		WebElement StateInput = driver.findElement(By.id("state"));
		StateInput.sendKeys(TheStateOfTheUser);
		
		WebElement CityInput = driver.findElement(By.id("city"));
		CityInput.sendKeys(TheCityOfTheUser);
		
		WebElement ZipCodeInput = driver.findElement(By.id("zipcode"));
		ZipCodeInput.sendKeys(TheZipCodeOfTheUser);
		
		WebElement MobileInput = driver.findElement(By.id("mobile_number"));
		MobileInput.sendKeys(TheMobileNumberOfTheUser);
		
		WebElement CreatAccountButton = driver.findElement(By.xpath("//button[@data-qa='create-account']"));
		CreatAccountButton.click();
	     
	    }
		
	
	
	    @Test(priority = 2)
        public void Logout() {
        driver.navigate().to("https://automationexercise.com/logout");
        
	    }
    
        @Test(priority = 3)
        public void login() {
        
        WebElement loginEmail = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
        
        loginEmail.sendKeys(TheEmailOfTheUser);
        
        WebElement ThePasswordInput = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        
        ThePasswordInput.sendKeys(TheEmailOfTheUser); 
        
        WebElement LoginButton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
        
        LoginButton.click(); 
        
        }
    
        @Test(priority = 4)
        public void deleteAccount () {
        	
        driver.navigate().to("https://automationexercise.com/delete_account");
        
        }

       //@AfterTest
       public void AfterFinishingTheTest() {
      
       }

     }
		
		

		
	
	
	


