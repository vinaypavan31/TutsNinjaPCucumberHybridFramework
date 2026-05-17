package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class RegisterPage {
	WebDriver driver;
	private ElementUtils elementUtils;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		elementUtils=new ElementUtils(driver);
	}
	
	@FindBy(id="input-firstname")
	private WebElement firstNameField;
	@FindBy(id="input-lastname")
	private WebElement lastNameField;
	@FindBy(id="input-email")
	private WebElement emailField;
	@FindBy(id="input-telephone")
	private WebElement telephoneField;
	@FindBy(id="input-password")
	private WebElement passwordField;
	@FindBy(id="input-confirm")
	private WebElement confirmPasswordField;
	@FindBy(name="agree")
	private WebElement agreeCheckBox;
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement continueButton;
	@FindBy(xpath="//input[@name='newsletter'][@value='1']")
	private WebElement newsLetterField;
	@FindBy(xpath="//div[contains(text(),'Warning')]")
	private WebElement duplicateEmailWarningMessage;
	@FindBy(xpath="//div[contains(text(),'Warning')]")
	private WebElement agreePrivacyWarningText;
	@FindBy(xpath="//div[@class='text-danger'][contains(text(),'First Name')]")
	private WebElement firstNameWarningText;
	@FindBy(xpath="//div[@class='text-danger'][contains(text(),'Last Name')]")
	private WebElement lastNameWarningText;
	@FindBy(xpath="//div[@class='text-danger'][contains(text(),'E-Mail')]")
	private WebElement emailWarningText;
	@FindBy(xpath="//div[@class='text-danger'][contains(text(),'Telephone')]")
	private WebElement telephoneWarningText;
	@FindBy(xpath="//div[@class='text-danger'][contains(text(),'Password')]")
	private WebElement passwordWarningText;
	public void enterFirstName(String firstNameText) {
		elementUtils.typeTextIntoElement(firstNameField, firstNameText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//firstNameField.sendKeys(firstNameText);
	}
	public void enterLastName(String lastNameText) {
		elementUtils.typeTextIntoElement(lastNameField, lastNameText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//lastNameField.sendKeys(lastNameText);
	}
	public void enterEmail(String emailText) {
		elementUtils.typeTextIntoElement(emailField, emailText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//emailField.sendKeys(emailText);
	}
	public void enterTelephone(String telephoneText) {
		elementUtils.typeTextIntoElement(telephoneField, telephoneText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//telephoneField.sendKeys(telephoneText);
	}
	public void enterPassword(String passwordText) {
		elementUtils.typeTextIntoElement(passwordField, passwordText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//passwordField.sendKeys(passwordText);
	}
	public void enterConfirmPassword(String confirmPasswordText) {
		elementUtils.typeTextIntoElement(confirmPasswordField, confirmPasswordText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//confirmPasswordField.sendKeys(confirmPasswordText);
	}
	public void selectAgreeCheckBox() {
		elementUtils.clickOnElement(agreeCheckBox, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//agreeCheckBox.click();
	}
	public AccountPage clickOnContinueButton() {
		elementUtils.clickOnElement(continueButton, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//continueButton.click();
		return new AccountPage(driver);
	}
	public void selectNewsLetterField() {
		elementUtils.clickOnElement(newsLetterField, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//newsLetterField.click();
	}
	public String getDuplicateEmailWarningText() {
		return elementUtils.getTextFromElement(duplicateEmailWarningMessage, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return duplicateEmailWarningMessage.getText();
	}
	public String getPrivacyPolicyWarning() {
		return elementUtils.getTextFromElement(agreePrivacyWarningText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return agreePrivacyWarningText.getText();
	}
	public String getFirstNameWarning() {
		return elementUtils.getTextFromElement(firstNameWarningText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return firstNameWarningText.getText();
	}
	public String getLastNameWarning() {
		return elementUtils.getTextFromElement(lastNameWarningText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return lastNameWarningText.getText();
	}
	public String getEmailWarning() {
		return elementUtils.getTextFromElement(emailWarningText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return emailWarningText.getText();
	}
	public String getTelephoneWarning() {
		return elementUtils.getTextFromElement(telephoneWarningText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return telephoneWarningText.getText();
	}
	public String getPasswordWarning() {
		return elementUtils.getTextFromElement(passwordWarningText, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return passwordWarningText.getText();
	}
	
}
