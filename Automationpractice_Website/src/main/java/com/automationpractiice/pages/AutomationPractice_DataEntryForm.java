package com.automationpractiice.pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.automationpractice.utils.AutomationPracticeCommonMethods;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class AutomationPractice_DataEntryForm extends AutomationPracticeCommonMethods 
{

	public AutomationPractice_DataEntryForm(WebDriver driver)
	{
		super(driver);
	}
	
	
	//Locators
	
	By Name=By.id("name");
	By Email=By.id("email");
	By Phone =By.id("phone");
	By Address=By.id("textarea");
	By Gender_Male=By.id("male");
	
	By Gender_FeMale=By.id("female");
	By Days_Checkbox=By.xpath("//label[@for='days']//following-sibling::div[@class='form-check form-check-inline']//input");
	By Country=By.id("country");
	By Country_Drop=By.xpath("//select[@id='country']//option");
	By Colors_List=By.xpath("//select[@id='colors']//option");
	By colors= By.id("colors");
	By Animals_sort=By.id("animals");
	
	//Date Picker 1
	By DatePicker1=By.xpath("//*[text()='Date Picker 1 (mm/dd/yyyy): ']/child::input");
	By Picker1_Calender_display=By.id("ui-datepicker-div");
	By Entire_calendar=By.id("ui-datepicker-div");
	By Act_month=By.xpath("//span[@class='ui-datepicker-month']");
	By Act_year=By.xpath("//span[@class='ui-datepicker-year']");
	By reverse_btn=By.xpath("//a[@title='Prev']");
	By Alldate=By.xpath("//table[@class='ui-datepicker-calendar']//td");
	By upload_file=By.id("singleFileInput");
	
	//Static Table Validation
	
	By BookTable_row=By.xpath("//table[@name='BookTable']//tr");
	By BookTable_column=By.xpath("//table[@name='BookTable']//td");
	By Dynamic_tabl_rows=By.xpath("//table[@id='taskTable']//tbody//tr");
	By Find_names=By.xpath("//table[@id='taskTable']//tbody//tr//td[1]");
	By CPU_LoadValue=By.xpath("//td[normalize-space()='Chrome']//following-sibling::td[contains(text(),'%')]");
	By CPU_Value_Notable=By.xpath("//strong[@class='chrome-cpu']");
	By Firefox_Disk=By.xpath("//td[normalize-space()='Firefox']//following-sibling::td[contains(text(),'MB/s')]");
	By FireFox_display_value=By.xpath("//strong[@class='firefox-disk']");
	By Pagination_Tbl=By.xpath("//table[@id='productTable']");
	By Pagi_tbl_rows=By.xpath("//table[@id='productTable']//tbody//tr");
    By Pagi_tbl_next=By.xpath("//ul[@id='pagination']//li");
    
    //Dynamic Button
    
    By Start_Button=By.name("start");
    By Stop_button=By.name("stop");
    
    //ALERTS validation
    
    By Smple_Alert=By.id("alertBtn");
    By COnfir_Alert=By.id("confirmBtn");
    By Promt_Alrt=By.id("promptBtn");
    By AfterSuccs_msg=By.id("demo");
	
    //Tab
    
    By tab=By.xpath("//button[text()='New Tab']");
    
    //MouseHover Function
    
    By Mainmenu=By.xpath("//button[@class='dropbtn']");
    By SubM=By.xpath("//a[text()='Mobiles']");
    By SubM_label=By.xpath("//div[@class='dropdown-content']//a[text()='Mobiles']");
    
    //-----------------Drag and Drop----------///
    
    By Drop=By.id("droppable");
    By Drag=By.id("draggable");
    
    //-----------Slider validation----------//
    
    By Sliders= By.xpath("//div[@id='slider-range']//span");
  
	
	
	
//Data Entry Form
	
	public void Basic_Details(String User_name,String User_Email,String User_Phone,String User_Address)
	{
		driver.findElement(Name).sendKeys(User_name);
		driver.findElement(Email).sendKeys(User_Email);
		driver.findElement(Phone).sendKeys(User_Phone);
		driver.findElement(Address).sendKeys(User_Address);
		JustScroll();
		Radio_Btn_status(Gender_FeMale);
		
		
	}
	
	public void Check_Details()
	{
		
	////////--------------	Type 1 Select CheckBox Using OCndition-----------------////
	
	List<WebElement>Days_Details=WaitAllElementVisible(Days_Checkbox);
		
		for(WebElement days:Days_Details)
		{
			
			days.click();
		}
		
		
//--------------------Type1 Using Select Class Dropdown/Values---------------------//////
		
		WebElement Country_value=driver.findElement(Country);
	    
		Select select=new Select(Country_value);
		List<WebElement>country_value=select.getOptions();
		
		for (WebElement value : country_value) 
		{
			System.out.println("Country List:"+value.getText());
			if(value.getText().equalsIgnoreCase("india"))
			{
				value.click();  //Since  only one value using Click Else -------select.selctByVisibleText(); 
				break;
			
		}
		}
		
		//Type1 Select Class_MultiSelectColorDropValues
		
				WebElement ColorValue=driver.findElement(colors);
			    
				Select select_color=new Select(ColorValue);
				List<WebElement>Color_value=select_color.getOptions();
				
				for (WebElement value : Color_value) 
				{

					if(value.getText().equalsIgnoreCase("red")||
							value.getText().equalsIgnoreCase("yellow")||
							value.getText().equalsIgnoreCase("green"))
					{
						select_color.selectByVisibleText(value.getText());
						
					
				}}
		
		int count=0;
					for (WebElement colorvalue : Color_value) 
					{

						if(colorvalue.isSelected())
						{
							
							System.out.println("Selected Color:"+colorvalue.getText());
							count++;
						}
							
						
					}
		
		
	
	
	System.out.println("Total Count:"+count);
	
	}
	
	
	
	//Sorted List --COPY& PASTE AND Compare Sort
	
	public void SortedAnimal()

	{
	
	    WebElement Animals_list=driver.findElement(Animals_sort);
        Select animal_select=new Select(Animals_list); 
        List<WebElement>All_animalList=animal_select.getOptions();
       
        List<String>Animal_actuallist=new ArrayList<>();
       
       for(WebElement animal:All_animalList)
       {
    	   Animal_actuallist.add(animal.getText().trim());
    	   
       }
	
       //Copy the Actual List
       List<String>Animal_Sortedlist=new ArrayList<>(Animal_actuallist);
       
       //Sort the List
       
       Collections.sort(Animal_Sortedlist);
	
	System.out.println("Actual List:"+Animal_actuallist);
	System.out.println("Sorted List:"+Animal_Sortedlist);
	
	
	if(Animal_actuallist.equals(Animal_Sortedlist))
	{
		System.out.println("PASS- Sorted");
	}
	
	else
	{
		System.out.println("Fail- NotSorted");
	}
	
	
	
// MultiSelect Animal From SortedList------MULTI SELECT---------
	
	for(WebElement sorted_animal:All_animalList)
	{
		String Animal_name=sorted_animal.getText().trim();
		
		if(Animal_name.equalsIgnoreCase("rabbit")||
				Animal_name.equalsIgnoreCase("lion")||
				Animal_name.equalsIgnoreCase("fox")||
				Animal_name.equalsIgnoreCase("zebra"))
		{
			animal_select.selectByVisibleText(Animal_name);
			
		}
	}
			
	int animal_count=0;
	
	for(WebElement selected_animal:All_animalList)
		
	
	{
		String Sorted_name=selected_animal.getText().trim();
		
		
		
		if(selected_animal.isSelected())
		{
			
			System.out.println("Selected Animal:"+Sorted_name);
			animal_count++;
			
		}
	}
	
		
	}
	
	
//////----------------------------	// Date Picker Calender----------------------//////

	
	
	public void DatePicker1_mm_dd_yyyy()
	{
		
		JustScroll();
		driver.findElement(DatePicker1).click();
		WaitToVisibilityElement(Entire_calendar);
		
	String Month="September";
	String Year= "2024";
	String date="22";
	
	while(true)
	{
		
		String ActualMonth=driver.findElement(Act_month).getText();
		String ActualYear=driver.findElement(Act_year).getText();
		
		if(ActualMonth.equalsIgnoreCase(Month)&& ActualYear.equalsIgnoreCase(Year))
		{
			break;
		}
		
		driver.findElement(reverse_btn).click();	
		
	}
		
	 List<WebElement>all_dates=WaitAllElementVisible(Alldate);
	 for(WebElement datee:all_dates)
	 {
		 String dates_text=datee.getText();
		 if(dates_text.equals(date))
		 {
			 datee.click();
			 break;
		 }
		 
		 
	 }	
		
		
	}
	
	public void  upload_files(String file)
	{
	
		driver.findElement(upload_file).sendKeys(file);
	}
	
	
	public void Static_Table_validation()
	{
		
		
		ScrollToElement(BookTable_row);
		List<WebElement>Book_Rows=driver.findElements(BookTable_row);
		
		System.out.println("Total Rows:"+Book_Rows.size());
		
		for(WebElement Rows:Book_Rows)
		{
			System.out.println("Rows:"+Rows.getText());
		
			if(Rows.getText().toLowerCase().contains("amit"))
			{
				
				System.out.println("Amit is found in this row");
			}
			
		}
		
	}
	
	public void Dynamic_Webtable()
	{
		
		
		List<WebElement>rows=driver.findElements(Dynamic_tabl_rows);
		System.out.println("Total Rows:"+rows.size());
		
//--------------------*********----------//CPU load of Chrome process----------------------*******-------//
		
		List<WebElement>Header_names=driver.findElements(Find_names);
		
		for (WebElement Element : Header_names) 
		{
			String Name_head=Element.getText();
			System.out.println("Header_names:"+Name_head);
			if(Name_head.equalsIgnoreCase("chrome"))
          {
	
	    String Cpu_value=driver.findElement(CPU_LoadValue).getText();
	    String Cpu_Notabl_value=driver.findElement(CPU_Value_Notable).getText();
	    
	    if(Cpu_value.equals(Cpu_Notabl_value))
	    {
	    	System.out.println("CPU load of Chrome process:"+Cpu_value);
	    	System.out.println("CPU load of Chrome is Equal");
	    }else
	    {
	    	System.out.println("CPU load of Chrome is not Equal");
	    }
	    break;
}
			
			
		}
	
		
	}

public void Firefox_validation() 


{
	Dynamic_Webtable_Reusable(Find_names, "Firefox", Firefox_Disk, FireFox_display_value);
	
	
	
}
	

//Pagination Table_Validation

     public void Pagination_table_Validation() throws InterruptedException
     {
	
	     js.executeScript("window.scrollBy(0,200)");
	     boolean found=false;
	     int PageIndex=0;
	     while(true)
	     {
	    	
	     List<WebElement>pag_table=driver.findElements(Pagi_tbl_rows);
	
	    for(int i=0;i<pag_table.size();i++)
	    {
	    	
	    	String name=pag_table.get(i).getText();
	    	if(name.toLowerCase().contains("tracker"))
	    	{
	    		System.out.println("Tracker Details:" +name);
	    		found=true;
	    		break;
	    	}
			
		}
	    
	    if(found)
	    {
	    	break;
	    }
	    List<WebElement>New_Btn_rows=driver.findElements(Pagi_tbl_next);
	    
	    
	    if(PageIndex+1>=New_Btn_rows.size())
	    {
	    	System.out.println("No more Pages");
	    	break;
	    }
	    
	    PageIndex++;
	    New_Btn_rows.get(PageIndex).click();
	    Thread.sleep(1000);
	    

	    		 
	     }
	
	     
}

     public void Dynamic_Button()
     {
    	 
    	//ScrollUp(); 
    	 ScrollToElement(Start_Button);
    	 driver.findElement(Start_Button).click();
    	 
    	 if(driver.findElement(Stop_button).isDisplayed())
    	 {
    		 
    		 System.out.println("START-button is changed to STOP button");
    	 }
    	 
     else
     {
    	 System.out.println("No changes in START button"); 
     }

	}
  
  public void ALERTs()
  {
	
	 js.executeScript("window.scrollBy(0,200)");
	 simple_AlertValidation(Smple_Alert);
	 Confirm_AlertValidation(COnfir_Alert, AfterSuccs_msg, "You pressed Cancel!");
	 Promtpt_msg_AlertValidation(Promt_Alrt, "Maria", AfterSuccs_msg,"Hi,Hello,Welcome!!!");
	 
	 
  }
   public void Tabs_validation()
   {
	   NewTab_Validation(tab);
     
  
}
	public void mouseHover()
	{
		MouseHover_Validation(Mainmenu, SubM_label);
		
	}
		
	public void Drag_Drop()
		
		{
			
			
	  ScrollToElement(Drag);
	  WebElement Droppable=driver.findElement(Drop);
	  WebElement Draggable=driver.findElement(Drag);
	  Actions actions=new Actions(driver);
	  actions.dragAndDrop(Draggable, Droppable).perform();
	  System.out.println(Droppable.getText() + " message displayed successfully");
	 
			
	}
	
	
	public void Slider_Validation()
	{
		List<WebElement>Slidersindex=driver.findElements(Sliders);
		WebElement Left_handle=Slidersindex.get(0);
		WebElement Right_handle=Slidersindex.get(1);
		
		Actions act=new Actions(driver);
		act.clickAndHold(Left_handle).moveByOffset(50, 0).release().perform();
		act.clickAndHold(Right_handle).moveByOffset(50,0).release().perform();
		
		
		
		
	}
}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

