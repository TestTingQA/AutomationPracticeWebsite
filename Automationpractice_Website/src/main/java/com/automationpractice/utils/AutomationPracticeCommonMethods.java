package com.automationpractice.utils;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class AutomationPracticeCommonMethods 

{
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;
    protected Alert alert;
    
 
    
    
    public AutomationPracticeCommonMethods(WebDriver driver)
    {
    	
       this.driver=driver;
       wait=new WebDriverWait(driver,Duration.ofSeconds(1000));
       js=(JavascriptExecutor)driver;
    	
    }
    
   
    // Just Scroll
    
    
    public void JustScroll()
    {
    	
    	js.executeScript("window.scrollBy(0,700)");
    }
    
    //ScrollToElement
    
    public void ScrollToElement(By locator)
    {
    	WebElement element= driver.findElement(locator);
        js.executeScript("arguments[0].scrollIntoView(true);",element);
        System.out.println("Page Scrolled Successfully");
    	
    }
    
    public WebElement WaitToVisibilityElement(By locator)
    {
    	
    	WebElement element=driver.findElement(locator);
    	
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    public List<WebElement>  WaitAllElementVisible(By locator)
    
    {
    	
    	List<WebElement> element=driver.findElements(locator);
    	return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    	
    }
    
    	
    public WebElement WaitToclickable(By locator)
    {
    	
    	WebElement element=driver.findElement(locator);
    	return wait.until(ExpectedConditions.elementToBeClickable(locator));
    
    }
    
    public boolean WaitTobeSelected(By locator)
    {
    	
    	WebElement element=driver.findElement(locator);
    	return wait.until(ExpectedConditions.elementToBeSelected(locator));
		
    	
    }
    
    public void Radio_btn(By locator)
    {
    	WebElement radioClick=WaitToVisibilityElement(locator);
    	radioClick.click();
    	
    }
    
    
   public WebElement Radio_Btn_status(By locator)
   {
	   
	   WebElement element=driver.findElement(locator);
	   String radio_value=element.getAttribute("value");
	  
	   if(element.isSelected())
	   {
		   System.out.println("Radio button already preselected");
		   
	   }else
	   {
		   element.click();
		   System.out.println(radio_value+ " is selected successfully");
	   }
	   return element;
	   
	   
   }
    
   public void Dynamic_Webtable_Reusable(By Fine_names,String processor,By Actual_Table_value,By  Actual_NoTable_value)
	{

		
//--------------------*********----------//CPU load of Chrome process----------------------*******-------//
		
		List<WebElement>AllHeader_names=driver.findElements(Fine_names);
		
		for (WebElement Element : AllHeader_names) 
		{
			String Name_head_text=Element.getText();
			System.out.println("Header_names:"+Name_head_text);
			if(Name_head_text.equalsIgnoreCase(processor))
         {
	
	    String Processor_Table_Value=driver.findElement(Actual_Table_value).getText();
	    String Processor_Display_Value=driver.findElement(Actual_NoTable_value).getText();
	    
	    if(Processor_Table_Value.equals(Processor_Display_Value))
	    {
	    	System.out.println(processor+ " Actual Value: "+Processor_Table_Value);
	    	System.out.println(processor+ " Actual Table Value and Display Value is Same");
	    }else
	    {
	    	System.out.println(processor+ " Actual Table Value and Display Value is not Same");
	    }
	    break;
}
			
			
		}
	
		
	}
   public void ScrollUp()
	{
		
	   js.executeScript("window.scrollBy(0,-1000)");
	   
		
	}
	
   public void simple_AlertValidation(By locator)
   {
	   
	   driver.findElement(locator).click();
	   alert=driver.switchTo().alert();
	  
	   System.out.println(alert.getText());
	   alert.accept();    
	   
   }

   public void Confirm_AlertValidation(By locator,By Confirm_Message,String Expected_mesg)
   {
	   
	   driver.findElement(locator).click();
	 // alert =driver.switchTo().alert();
	  wait.until(ExpectedConditions.alertIsPresent());
	   System.out.println(alert.getText());
	   alert.dismiss();
	   
	   String Alert_validationmsg= driver.findElement(Confirm_Message).getText();
	   System.out.println("Confrimation Message is:"+Alert_validationmsg);
	   Assert.assertEquals(Alert_validationmsg, Expected_mesg);
	    
	   
   }
   
   
   public void Promtpt_msg_AlertValidation(By locator,String NewMessage,By Prompt_succS_msg,String Expected_msg)
   
   {
	   
	   
	   driver.findElement(locator).click();
	   alert=wait.until(ExpectedConditions.alertIsPresent());
	   //alert=driver.switchTo().alert();
	   alert.sendKeys(Keys.COMMAND+"A");
	   alert.sendKeys(NewMessage);
	   alert.accept();
	   String Promt_SuccessMsg=driver.findElement(Prompt_succS_msg).getText();
	   System.out.println("PromptSuccess_msg is:" +Promt_SuccessMsg);
	   Assert.assertTrue(Promt_SuccessMsg.contains("Hello "+ NewMessage +"! How are you today?"));
 	   
    }
   
   
   //-------------------Switch TO window -------------//////
    
   public void NewTab_Validation(By Tab_locator)
   {
	   String ParentWindow=driver.getWindowHandle();
	   driver.findElement(Tab_locator).click();
	   Set<String>All_window=driver.getWindowHandles();
	   for(String window:All_window)
	   {
		   
		   if(!window.equals(ParentWindow))
		   {
			   
			  driver.switchTo().window(window) ;
			  break;
			   
		   }}
		   System.out.println("Switched to New Tab");
		   driver.close();
		   driver.switchTo().window(ParentWindow);
		   System.out.println("Switched to Main window");
	   }
   
   
   //--------------MouseHover--------------////////////////
   
   public void MouseHover_Validation(By locator,By SubMenu)
   {
	   
	   WebElement element=driver.findElement(locator);
	   Actions actions=new Actions(driver);
	   actions.moveToElement(element).perform(); // Main Menu
	   WaitToclickable(SubMenu);
	   WebElement subMenu=driver.findElement(SubMenu);
	   System.out.println(subMenu.getText() + " SubMenu Clicked Successfully");
	   actions.moveToElement(subMenu).click().perform();
	  
	   
	   
   }
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
	   
   }
   
