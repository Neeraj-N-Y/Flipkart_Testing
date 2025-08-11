package Project;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Handler 
{
//	Launch any browser as per the user input ex: Chrome/Firefox.
//	Open the online shopping website ex: https://www.flipkart.com/.
//	Handle the pop-ups if any.
//	In the search box enter the keyword “mobiles” and select “mobiles under 15000” in the auto search options
//	Verify the results displayed are according to search criteria
//	In the Filters section, drag the price bar to 10000 as max price
//	Select the operating system version name as “Pie”
//	Click on “Newest First” to display latest products on top.
//	Display the first five mobiles “Name” and “Price”.
//	Add a check point to validate whether the first mobile price is “Less than 30000”.
//	Close the browser.
	
	
	public static void main(String[] args) throws InterruptedException 
	{
	
//		Opening Browser and connecting to URL
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get("https://cognizantonline.sharepoint.com/sites/Be.Cognizant/SitePages/Home.aspx");
//		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/div/div/div[1]/div/div[2]/div[1]/div/div/div/div/div/div[2]/button/span")).click();
//		driver.findElement(By.xpath("//span[text()='Bluebolt']")).click();
//		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
//		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
//		System.out.println(driver.getTitle());
//		WebElement el = driver.findElement(By.xpath("//input[@value='12345']"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].removeAttribute('disabled')", el);
//		el.clear();
//		Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!

		//		Implicit wait and maximizing window
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
//		Finding and searching mobiles by passing values
		System.out.println(driver.getTitle());
		WebElement el = driver.findElement(By.cssSelector("input[name = 'q']"));
		el.sendKeys("mobiles ");				
		
		
//		Searching suggestions for mobiles under 15000
		

		System.out.println(driver.getTitle());
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("li._3D0G9a"))));
		List<WebElement> list = driver.findElements(By.cssSelector("li._3D0G9a"));
		for(WebElement a : list)
		{
			if(a.findElement(By.xpath("div/a/div[2]")).getText().contains("under 15000"))
			{
				a.findElement(By.xpath("div/a/div[2]"));
				Actions act = new Actions(driver);
				act.click(a).perform();
				break;
			}
		}
		
		
		
//		Drag max price bar to 10000

		System.out.println(driver.getTitle());
		Actions action = new Actions(driver);
		WebElement maxprice = driver.findElement(By.xpath("//div[@class='iToJ4v D0puJn']/div"));
		action.dragAndDropBy(maxprice,-165,0).perform();
		
		
//		Select OS and select PIE
		System.out.println(driver.getTitle());
		driver.navigate().refresh();
		Actions act = new Actions(driver);
		WebElement OS = driver.findElement(By.xpath("//div[text()='Operating System Version Name']"));
		act.moveToElement(OS).perform();
		
		OS.click();
		WebElement More = driver.findElement(By.xpath("//span[text()='12 MORE']"));
		act.moveToElement(More).perform();
		More.click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[text()='Pie']"))));
		WebElement Pie = driver.findElement(By.xpath("//div[text()='Pie']"));
		act.scrollToElement(Pie).perform();
		Pie.click();
		driver.navigate().refresh();
		
//		Clicking and sorting newest first

		System.out.println(driver.getTitle());
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='zg-M3Z' and text()='Newest First']")));
		driver.findElement(By.xpath("//div[@class='zg-M3Z' and text()='Newest First']")).click();
			
		
		
//		Fetching Top 5 Mobiles and printing details
		
		int i=0;
		driver.navigate().refresh();
		List<WebElement> mobiles = driver.findElements(By.xpath("//div[@class='_75nlfW']"));
		for(WebElement mobile : mobiles)
		{
			if(i>=0 && i<=5)
			{
				System.out.println(mobile.findElement(By.cssSelector("div.KzDlHZ")).getText()+" cost : "+mobile.findElement(By.cssSelector("div.Nx9bqj")).getText());
			}
			else if(i>=6)
			{
				break;
			}
			i++;
			
		}
		
//		<img class="errorImg" alt="surge" src=" https://rukminim1.flixcart.com/www/800/800/promos/28/09/2023/735e2a1e-ab96-41c2-b875-56c25c233a29.png?q=100">
//		/html/body/div/div/main/div/div/img
//		<img src="//static-assets-web.flixcart.com/fk-p-linchpin-web/fk-cp-zion/img/error-no-search-results_2353c5.png">
		
		
//		Closing Browser
		driver.quit();
	}
}