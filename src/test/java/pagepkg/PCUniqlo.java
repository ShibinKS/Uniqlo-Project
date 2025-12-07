package pagepkg;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PCUniqlo {
	WebDriver driver;
	
	//		===Cookies===
	@FindBy(xpath="//*[@id=\"navigation\"]/button/span")
	WebElement albox;
	@FindBy(xpath="//*[@id=\"onetrust-accept-btn-handler\"]")
	WebElement cookies;
	public void cookiesClose() {
		albox.click();
		cookies.click();
	}
	
	//		===Logo Verification===
	@FindBy(xpath="/html/body/div[1]/div/undefined/div/div/div/main/div/div/div/div/div/div[2]/div[1]/div/nav/div[1]/div[1]/h1/a")
	WebElement logo;
	public void logoVerification() {
		boolean log=logo.isDisplayed();
		Assert.assertTrue(log);
	}
	
	//		===Title Verification===
	public String titleVerification() {
		String expTitle="UNIQLO INDIA: PREMIUM CLOTHING FOR MEN, WOMEN & KIDS";
		String actTitle=driver.getTitle();
		System.out.println(actTitle);
		Assert.assertEquals(expTitle, actTitle);
		return actTitle;
	}
	
	@FindBy(xpath="/html/body/div[1]/div/undefined/div/div/div/main/div/div/div/div/div/div[2]/div[3]/div/div[2]/div/button[3]")
	WebElement profile;
	public void profileClick() throws Exception {
		Thread.sleep(2000);
		profile.click();
	}
	
	@FindBy(xpath="//*[@id=\"modal-root\"]/div[2]/div/section/div/div/div/div/div[2]/div/button")
	WebElement ok;
	public void okButton() {
		ok.click();
	}
	
	//		===DataDriven===
	@FindBy(name="login_id")
	WebElement email;
	@FindBy(name="password")
	WebElement password;
	@FindBy(xpath="/html/body/div[1]/div[2]/div/div/div[1]/div[3]/form/div[5]/a")
	WebElement login;
	public void setValues(String usrnm, String pswd) {
		email.clear();
		email.sendKeys(usrnm);
		password.clear();
		password.sendKeys(pswd);
	}
	public void logIn() {
		login.click();
	}
	
	//		===Home===
	@FindBy(xpath="//*[@id=\"bottomNav\"]/div[2]/button")
	WebElement home;
	public void homeButton(){
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		home.click();
	}
	
	//		==search===
	@FindBy(xpath="//*[@id=\"bottomNav\"]/div[2]/div/button[2]/span")
	WebElement search;
	public void searchButton() {
		search.click();
	}
	@FindBy(id="bottomNavSearchInput")
	WebElement searchField;
	public void searchBox(String searchTxt) throws Exception {
		Thread.sleep(1500);
		searchField.sendKeys(searchTxt+Keys.ENTER);
	}
	
	//		===Selecting Tshirt -> add to cart -> close popup===
	public void scrollDown() throws Exception {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,350)");
	}
	@FindBy(xpath="//*[@id=\"root\"]/div/undefined/div[1]/div/div/main/div/div[2]/div/div/div[1]/section/div[2]/div[2]/div/div/article[1]/a/div/div[1]/div/div/img")
	WebElement firstPro;
	public void FirstProd() throws Exception{
		firstPro.click();
		Thread.sleep(4000);
	}
	public void scrollDown1() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,1000)");
	}
	@FindBy(xpath="//*[@id=\"right\"]/div[2]/div[4]/div[1]/div/div[2]/button")
	WebElement addcart;
	public void addToCart() throws Exception {
		//Thread.sleep(2000);
		addcart.click();
	}
	@FindBy(xpath="//*[@id=\"modal-root\"]/div[3]/div/section/div/div[1]/header/button/div/span")
	WebElement cartclose;
	public void cartpopclose() throws Exception {
		Thread.sleep(2000);
		cartclose.click();							
	}
	
	//		===going back===
	public void back() {
		driver.navigate().to("https://www.uniqlo.com/in/en/search/?q=T%20Shirt");
	}
	
	//		===sortby
	@FindBy(xpath="//*[@id=\"headroomElement\"]/div/div/div/div/div[2]/div/div/div[2]/div/div/div")
	WebElement sort;
	@FindBy(xpath="/html/body/div[1]/div/undefined/div[1]/div/div/main/div/div[2]/div/div/div[1]/section/div[1]/div/div/div/div/div[2]/div/div/div[2]/div/div/ul/li[5]")
	WebElement newarrival;
	public void SortBy() {
		sort.click();
		Actions act=new Actions(driver);
		act.moveToElement(newarrival).click().perform();
	}
	
	//		===	adding product to cart===
	@FindBy(xpath="/html/body/div[1]/div/undefined/div[1]/div/div/main/div/div[2]/div/div/div[1]/section/div[2]/div[2]/div/div/article[1]/a/div/div[1]/div/div/img")
	WebElement newArrPro;
	public void newArrivalProduct() throws Exception {
		Thread.sleep(2000);
		newArrPro.click();
	}
	
	//		===cart===
	@FindBy(xpath="//*[@id=\"fr-global-nav-inner\"]/div[2]/div[3]/a/span/span/div")
	WebElement cart;
	public void cartClick() {
		cart.click();
	}
	
	//		==ScreenShot
	public void screenShot() throws Exception {
		Thread.sleep(6000);
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("./Screenshot/cart.png"));
	}
	
	
	public PCUniqlo(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

}
