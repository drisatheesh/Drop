package assignment2;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DragDrop2 extends Base {

	 public void dragAnDDrop()
	 {
		 WebElement drag=driver.findElement(By.xpath("//b[text()='DRAG ME TO MY TARGET!']"));
		 Actions actions=new Actions(driver);
		 actions.moveToElement(drag).click();
		 actions.doubleClick(drag).perform();
		 WebElement drop=driver.findElement(By.xpath("//div[@id='droppable']"));
		 actions.dragAndDrop(drag, drop).build().perform();
	 }
	 public void doubleClick()
	 {
		 WebElement doubleclick=driver.findElement(By.xpath("//div[@id='double-click']"));
		 Actions actions=new Actions(driver);
		 actions.doubleClick(doubleclick).perform();
	 }
	 public void mouseHover1()
	 {
		 //WebElement mouse=driver.findElement(By.xpath("//button[@class='dropbtn'][1]"));
		 //WebElement mouse2=driver.findElement(By.xpath("//button[text()='Hover Over Me Second!']"));
		 WebElement mouse3=driver.findElement(By.xpath("//button[text()='Hover Over Me Third!']"));
		 Actions actions=new Actions(driver);
		 actions.moveToElement(mouse3).build().perform();
		 
	 }
	 public void clickAndHold()
	 {
		 WebElement click=driver.findElement(By.xpath("//p[text()='Click and Hold!']"));
		 Actions actions=new Actions(driver);
		 actions.clickAndHold(click).build().perform();
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DragDrop2 dragdrop2=new DragDrop2();
		dragdrop2.intializeBrowser();
		//dragdrop2.dragAnDDrop();
		//dragdrop2.doubleClick();
		//dragdrop2.mouseHover1();
		dragdrop2.clickAndHold();
		
		
	}

}
