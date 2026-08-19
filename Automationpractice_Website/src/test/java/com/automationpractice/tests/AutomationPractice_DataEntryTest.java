package com.automationpractice.tests;

import org.testng.annotations.Test;

import com.automationpractice.base.AutomationPracticeBaseTest;
import com.automationpractiice.pages.AutomationPractice_DataEntryForm;

public class AutomationPractice_DataEntryTest extends AutomationPracticeBaseTest 



{
	
	@Test(enabled=true)
   public void basicUserdetails() throws InterruptedException 
   
   {
	   
		AutomationPractice_DataEntryForm De=new AutomationPractice_DataEntryForm(driver);
		De.Basic_Details("Ammu", "Ammu@gmail.com","12345","123,Main Street,Texas-56055");
		De.Check_Details();
		De.SortedAnimal();
		De.DatePicker1_mm_dd_yyyy();
		De.upload_files(System.getProperty("user.dir") + "/Test_data/Butterfly.jpg");
		De.Static_Table_validation();
		De.Dynamic_Webtable();
		De.Firefox_validation();
		De.Pagination_table_Validation();
		De.Dynamic_Button();
		De.ALERTs();
		De.Tabs_validation();
		De.mouseHover();
		De.Drag_Drop();
		De.Slider_Validation();
	   
	
	   
   }
	
	
	
	
	
	
}
