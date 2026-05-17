package stepdefinitions;

import org.junit.Assert;

import org.openqa.selenium.WebDriver;

import factory.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.CommonUtils;

public class Login {
	WebDriver driver;
	private LoginPage loginPage;
	private AccountPage accountPage;
	private CommonUtils commonUtils;
	private DriverFactory driverFactory;
	@Given("User has navigated to login page")
	public void User_has_navigated_to_login_page() {
		driverFactory=new DriverFactory();
		driver = driverFactory.getDriver();
		HomePage homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		loginPage = homePage.selectLoginOption();

	}

	@When("^User has enters valid email address (.+) into email field$")
	public void user_has_enters_valid_email_address_into_email_field(String email) {

		loginPage.enterEmail(email);

	}

	@And("^User has enters valid password (.+) into password field$")
	public void user_has_enters_valid_password_into_password_field(String password) {

		loginPage.enterPassword(password);

	}

	@And("User clicks on Login button")
	public void user_clicks_on_login_button() {
		accountPage = loginPage.clickOnLoginButton();

	}

	@Then("User should get Successfully logged in")
	public void user_should_get_successfully_logged_in() {

		Assert.assertTrue(accountPage.displayStatusOfEditYourAccountInformation());
	}

	@When("User enters invalid email address into email field")
	public void user_enters_invalid_email_address_into_email_field() {
		commonUtils=new CommonUtils();
		loginPage.enterEmail(commonUtils.getEmailWithTimeStamp());

	}

	@When("User enters inavlid password {string} into password field")
	public void user_enters_inavlid_password_into_password_field(String invalidPassword) {
		loginPage.enterPassword(invalidPassword);

	}

	@Then("User should get proper warning message about credentials mismatch")
	public void user_should_get_proper_warning_message_about_credentials_mismatch() {

		Assert.assertTrue(
				loginPage.getWarningMessageText().contains("Warning: No match for E-Mail Address and/or Password."));
	}

	@When("User dont enter email address into email field")
	public void user_dont_enter_email_address_into_email_field() {

		loginPage.enterEmail("");
	}

	@When("User dont enter password into password field")
	public void user_dont_enter_password_into_password_field() {
		loginPage.enterPassword("");
	}

}
