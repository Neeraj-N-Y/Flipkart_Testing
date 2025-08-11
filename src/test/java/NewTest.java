import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NewTest {
  
	public WebDriver driver;
	public SoftAssert sa = new SoftAssert();
	public FileInputStream filein;
	public FileOutputStream fileout;
	public WebDriverWait wait;
	public Actions act;
	public String url = "https://www.flipkart.com";
	
	@BeforeClass
	@Parameters({"browser"})
	public void setup(String browser)
	{
		switch (browser) 
		{
			case "chrome":	
				driver = new ChromeDriver();
				break;
			case "edge":	
				driver = new EdgeDriver();
				break;
			default:
				System.out.println("Browser Could not open");
				return;
		}

		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}
	
	@BeforeMethod
	void popUpHandling() 
	{
		try {
		    WebElement popup = driver.findElement(By.className("_30XB9F"));
		    popup.click();
		} catch (NoSuchElementException e) {
		    
		}
		Assert.assertTrue(true);
	}
	
	@BeforeMethod
	void handleErrorPage()
	{
		try {
			WebElement error = driver.findElement(By.xpath("//img[@class='errorImg']"));
			driver.navigate().refresh();
		} catch (Exception e) {
			
		}
	}
	
	@Test(priority = 0)
	public void checkLogo()
	{
		WebElement logo = driver.findElement(By.xpath("//img[@title='Flipkart']"));
		if(logo.isDisplayed())
		{
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	
	@Test(priority = 1)
	public void urlValidation()
	{
		Assert.assertEquals("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!", driver.getTitle());
	}
	
	@Test(priority = 2)
	public void checkInputFeild()
	{
		try {
			WebElement el = driver.findElement(By.cssSelector("input[name = 'q']"));
			Assert.assertTrue(true);
		} catch (Exception e) {
			Assert.assertTrue(false);
			System.out.println("Input feild cannot be found");
		}
		
		
	}
	
	@Test(priority = 3,dependsOnMethods = "checkInputFeild")
	public void search()
	{
		WebElement el = driver.findElement(By.cssSelector("input[name = 'q']"));
		el.sendKeys("mobiles ");
	}
	
	
	@Test(priority = 4,dependsOnMethods = "search")
	@Parameters({"browser"})
	public void check_selectSuggestions(String browser)
	{
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("li._3D0G9a"))));
		List<WebElement> list = driver.findElements(By.cssSelector("li._3D0G9a"));
		for(WebElement a : list)
		{
			if(list.size()==0)
			{
				break;
			}
			if(a.findElement(By.xpath("div/a/div[2]")).getText().contains("under 15000"))
			{
				a.findElement(By.xpath("div/a/div[2]"));
				act = new Actions(driver);
				act.click(a).perform();
				Assert.assertTrue(true);
				return;
			}
		}
		TakesScreenshot ts =(TakesScreenshot) driver;
		File f = ts.getScreenshotAs(OutputType.FILE);
		File pic;
		if(browser.equals("chrome"))
		{
			pic = new File("C:\\Users\\2419352\\eclipse-workspace\\Mini_Project\\src\\test\\resources\\chrome.png");
		}
		else
		{
			pic = new File("C:\\Users\\2419352\\eclipse-workspace\\Mini_Project\\src\\test\\resources\\edge.png");
		}
		f.renameTo(pic);
		WebElement el = driver.findElement(By.cssSelector("input[name = 'q']"));
		el.sendKeys("under 15000");
		el.sendKeys(Keys.ENTER);
		Assert.assertTrue(false);
		
	}
	
	
	@Test(priority = 5)
	public void verifyResult1()
	{
		for(WebElement a :driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']")))
		{
			if(Integer.parseInt(a.getText().replaceAll(",", "").replaceAll("₹","")) > 20000)
			{
				System.out.println(Integer.parseInt(a.getText().replaceAll(",", "").replaceAll("₹","")));
				System.out.println("The records are not according to search");
				Assert.assertTrue(false);
			}
		}
		System.out.println("The records are according to search");
		Assert.assertTrue(true);
	}
	
	
	@Test(priority = 6, dependsOnMethods= {"verifyResult1"})
	public void setMaxPrice()
	{
		act = new Actions(driver);
		WebElement maxprice = driver.findElement(By.xpath("//div[@class='iToJ4v D0puJn']/div"));
		act.dragAndDropBy(maxprice,-165,0).perform();
	}
	
	
	@Test(priority = 7, dependsOnMethods= {"verifyResult1"})
	public void selectOperatingSystem()
	{
		driver.navigate().refresh();
		act = new Actions(driver);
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
	}
	
	@Test(priority = 8, dependsOnMethods= {"verifyResult1"})
	public void selectNewestFirst()
	{
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='zg-M3Z' and text()='Newest First']")));
		driver.findElement(By.xpath("//div[@class='zg-M3Z' and text()='Newest First']")).click();
		driver.navigate().refresh();
	}
	
	@Test(priority = 9, dependsOnMethods= {"verifyResult1"})
	public void checkFirstMobile()
	{
		if(Integer.parseInt(driver.findElement(By.xpath("//div[@class='Nx9bqj _4b5DiR'][1]")).getText().replaceAll(",", "").replaceAll("₹","")) > 30000)
			{
				Assert.assertTrue(false);
				System.out.println("First mobile price is not Less than 30000");
			}
		System.out.println("First mobile price is Less than 30000");
		Assert.assertTrue(true);
		
	}
	
	@Test(priority = 10, dependsOnMethods= {"verifyResult1"})
	@Parameters({"browser"})
	public void fetchingResult(String browser) throws IOException
	{
		int i=0;
		List<WebElement> mobiles = driver.findElements(By.xpath("//div[@class='_75nlfW']"));
		if(mobiles.size()==0)
		{
			Assert.assertTrue(false);
		}
		// Create Excel workbook and sheet
		        XSSFWorkbook workbook = new XSSFWorkbook();
		        XSSFSheet sheet = workbook.createSheet(browser);

		        // Create header row
		        Row header = sheet.createRow(0);
		        header.createCell(0).setCellValue("Browser");
		        header.createCell(1).setCellValue("Mobile Name");
		        header.createCell(2).setCellValue("Cost");
		        int rowNum = 1; 
		        // Start from second row
		        for (WebElement mobile : mobiles) 
		        {
		            if (i >= 0 && i <5) 
		            {
		                String mobileName = mobile.findElement(By.cssSelector("div.KzDlHZ")).getText();
		                String cost = mobile.findElement(By.cssSelector("div.Nx9bqj")).getText().replaceAll(",", "").replaceAll("₹", "");

		                // Print to console
		                System.out.println(browser +" "+ mobileName + " cost : " + cost); // Replace "Chrome" with your browser variable if needed

		                // Write to Excel
		                Row row = sheet.createRow(rowNum++);
		                row.createCell(0).setCellValue(browser); // Replace with browser variable if needed
		                row.createCell(1).setCellValue(mobileName);
		                row.createCell(2).setCellValue(cost);
		            }
		            
		            else if (i >= 6) 
		            {
		                break;
		            }
		            i++;
		        }

		        // Save Excel file
		        switch (browser) {
				case "chrome":
					try (FileOutputStream fileOut = new FileOutputStream("C:\\Users\\2419352\\eclipse-workspace\\Mini_Project\\src\\test\\resources\\Excel\\Output1.xlsx")) {
			            workbook.write(fileOut);
			        }
					break;
				case "edge":
					try (FileOutputStream fileOut = new FileOutputStream("C:\\Users\\2419352\\eclipse-workspace\\Mini_Project\\src\\test\\resources\\Excel\\Output2.xlsx")) {
			            workbook.write(fileOut);
			        }
					break;

				default:
					break;
				}
		        

		        workbook.close();
	}
	
	@AfterClass
	public void close() throws IOException
	{
//		filein.close();
//		fileout.close();
		driver.quit();
	}
	
}
