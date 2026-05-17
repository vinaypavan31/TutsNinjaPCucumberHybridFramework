package stepdefinitions;

import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountPage;
import pages.HomePage;
import pages.RegisterPage;
import utils.CommonUtils;

public class Register {
	WebDriver driver;
	private RegisterPage registerPage;
	private AccountPage accountPage;
	private CommonUtils commonUtils;
	private DriverFactory driverFactory;
	@Given("User navigates to register account page")
	public void user_navigates_to_register_account_page() {
		driverFactory=new DriverFactory();
		driver = driverFactory.getDriver();
		HomePage homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		registerPage = homePage.selectRegisterOption();

	}

	@When("User enters the below details")
	public void user_enters_the_below_details(DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.
		Map<String, String> dataMap = dataTable.asMap(String.class, String.class);
		commonUtils=new CommonUtils();
		registerPage.enterFirstName(dataMap.get("firstName"));
		registerPage.enterLastName(dataMap.get("lastName"));
		registerPage.enterEmail(commonUtils.getEmailWithTimeStamp());
		registerPage.enterTelephone(dataMap.get("telephone"));
		registerPage.enterPassword(dataMap.get("password"));
		registerPage.enterConfirmPassword(dataMap.get("password"));

	}

	@When("User select Privacy Policy")
	public void user_select_privacy_policy() {
		registerPage.selectAgreeCheckBox();
	}

	@When("User clicks on Continue button")
	public void user_clicks_on_continue_button() {
		accountPage = registerPage.clickOnContinueButton();

	}

	@Then("User account should get created sussessfully")
	public void user_account_should_get_created_sussessfully() {

		Assert.assertEquals("Your Account Has Been Created!", accountPage.getAccountCreatedHeaderText());

	}

	@When("User selects Yes for NewsLetter")
	public void user_selects_yes_for_news_letter() {
		registerPage.selectNewsLetterField();

	}

	@Then("User should get a proper warning about duplicate email")
	public void user_should_get_a_proper_warning_about_duplicate_email() {

		Assert.assertTrue(
				registerPage.getDuplicateEmailWarningText().contains("Warning: E-Mail Address is already registered"));
	}

	@When("User dont enter any details into fields")
	public void user_dont_enter_any_details_into_fields() {

	}

	@Then("User should get a proper warning messages for every mandatory field")
	public void user_should_get_a_proper_warning_messages_for_every_mandatory_field() {
		Assert.assertTrue(
				registerPage.getPrivacyPolicyWarning().contains("Warning: You must agree to the Privacy Policy!"));
		Assert.assertEquals(registerPage.getFirstNameWarning(), "First Name must be between 1 and 32 characters!");
		Assert.assertEquals(registerPage.getLastNameWarning(), "Last Name must be between 1 and 32 characters!");
		Assert.assertEquals(registerPage.getEmailWarning(), "E-Mail Address does not appear to be valid!");
		Assert.assertEquals(registerPage.getTelephoneWarning(), "Telephone must be between 3 and 32 characters!");
		Assert.assertEquals(registerPage.getPasswordWarning(), "Password must be between 4 and 20 characters!");

	}

	@When("User enters the below details into below fields with duplicate email")
	public void user_enters_the_below_details_into_below_fields_with_duplicate_email(DataTable dataTable) {
		Map<String, String> dataMap = dataTable.asMap(String.class, String.class);
		registerPage = new RegisterPage(driver);
		registerPage.enterFirstName(dataMap.get("firstName"));
		registerPage.enterLastName(dataMap.get("lastName"));
		registerPage.enterEmail(dataMap.get("email"));
		registerPage.enterTelephone(dataMap.get("telephone"));
		registerPage.enterPassword(dataMap.get("password"));
		registerPage.enterConfirmPassword(dataMap.get("password"));

	}

}
