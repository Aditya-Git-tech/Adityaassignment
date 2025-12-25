package Base;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
public static WebDriver driver=new ChromeDriver();
	
	@BeforeClass
	public void openBrowser() throws IOException
	{
		File f=new File();
		String url = f.readPropertyData("url");
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	@AfterClass
	public void closeBrowser()
	{
			driver.quit();
	}
}
