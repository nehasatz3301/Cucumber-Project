package BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
public static WebDriver driver;


public static void setup()
{
WebDriverManager.chromedriver().setup();
driver = new ChromeDriver();
driver.manage().window().maximize();
}


public static void launchUrl(String url) {
    driver.get(url);
}

public static void sendkeys(WebElement element, String value) {
	element.sendKeys(value);
}

public static void click(WebElement element) {
	element.click();
}

public static void clear(WebElement element) {
	element.clear();
}

public static void dropDown(WebElement element,String data) {
	Select s = new Select(element);
	s.selectByValue(data);
}
	public static void dropDown1(WebElement element,String data) {
		Select s = new Select(element);
	s.selectByVisibleText(data);
}


public static String getattribute(WebElement element, String value) {
	String order = element.getAttribute(value);
	return order;
}


public static void checkbox(WebElement element) {
    if (element.isSelected()) {
        element.click();
    }
}

public static void tearDown() {
    if (driver != null) {
        driver.quit();
    }
}}
