package assignment2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
public WebDriver driver;
public void intializeBrowser()
{
	driver=new ChromeDriver();
	driver.get("https://webdriveruniversity.com/Actions/index.html#");
	driver.manage().window().maximize();
	
}
public void quitAndClose()
{
	driver.quit();
	driver.close();
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Base base=new Base();
		base.intializeBrowser();
		base.quitAndClose();
	}

}
