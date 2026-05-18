package test.prg.cc;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Google {
  @Test
  public void f() {
	  WebDriverManager.chromedriver().setup();
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.co.in/");
  }
	for(int i=1;i<=10;i++)
		{
			System.out.println("The Number is:"+i);
		}
}
