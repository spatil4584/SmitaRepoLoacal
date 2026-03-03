package POMClasses;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FormPage {
     WebDriver driver;
    public Actions act;
    JavascriptExecutor js;
    WebDriverWait wait;
    
  @FindBy(xpath="//h5[text()='Elements']")
  private WebElement Elements;

  @FindBy(xpath="//span[text()='Text Box']")
  private WebElement textbox;
  
    @FindBy(xpath = "//input[@id = 'userName']")
    private WebElement FullName;

    @FindBy(xpath = "//input[@type='email']")
    private WebElement userEmail;

    @FindBy(id = "currentAddress")
    private WebElement CurrentAddress;

    @FindBy(id = "permanentAddress")
    private WebElement PermanentAddress;

    @FindBy(id = "submit")
    private WebElement SubmitButton;

    public FormPage(WebDriver driver) {
//    	if(driver==null)
//    	{
//    		throw new IllegalArgumentException("WebDriver cannot be null in FormPage");
//    	}
        this.driver = driver;
        act = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }
    
    public void ClickOnTextBox()
    {
    	js.executeScript("arguments[0].click();", Elements); 
    	textbox.click();
    }
    public String EnterFullName(String Name) throws InterruptedException {
    	
        String a = FullName.getAttribute("class");
        FullName.sendKeys(Name);
        System.out.println(a);
        return Name;
    }

    public String EnteruserEmail(String Email) {
        userEmail.sendKeys(Email);
        return Email;
    }

    public String EnterCurrentAddress(String CA) {
        CurrentAddress.sendKeys(CA, Keys.ENTER);
        return CA;
    }

    public String EnterPermanentAddress(String PA) {
        PermanentAddress.sendKeys(PA);
        return PA;
    }

    public void ClickOnsubmitButton() {
        SubmitButton.submit();
    }
    
}
