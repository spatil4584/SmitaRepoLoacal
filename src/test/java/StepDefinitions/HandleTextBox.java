package StepDefinitions;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

import POMClasses.FormPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import support.BaseClass;
import support.PropertiesFile;

public class HandleTextBox {
	private WebDriver driver;
	public Properties config;
	FormPage formpage;

	@Given("user is on Home page")
	public void user_is_on_login_page() throws IOException, InterruptedException {
		driver = BaseClass.driver;
		config = PropertiesFile.GetDataFromPropertiesFiles();
		driver.get(config.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		formpage = new FormPage(driver);

	}

	@When("user click on textBox and enters {string} and {string}")
	public void user_enters_valid_credentials(String Username, String Email) throws InterruptedException {
		formpage.ClickOnTextBox();
		formpage.EnterFullName(Username);
		formpage.EnteruserEmail(Email);
		Thread.sleep(10000);
	}

	@And("user enter {string} and {string}")
	public void user_should_be_redirected_to_the_dashboard(String CurrentAddress, String PermanentAddress) {
		formpage.EnterCurrentAddress(CurrentAddress);
		formpage.EnterPermanentAddress(PermanentAddress);
	}

	@Then("user click on Submit button")
	public void user_should_be_redirected_to_the_dashboard() {

		formpage.ClickOnsubmitButton();
	}

}
