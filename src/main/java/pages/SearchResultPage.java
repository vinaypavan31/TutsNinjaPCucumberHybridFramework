package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class SearchResultPage {
	WebDriver driver;
	private ElementUtils elementUtils;
	public SearchResultPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		elementUtils=new ElementUtils(driver);
	}
	
	@FindBy(linkText="HP LP3065")
	private WebElement hpProduct;
	@FindBy(xpath="//p[contains(text(),'no product')]")
	private WebElement noProductMessage;
	public boolean isProductDisplayed() {
		return elementUtils.displayStatusOfElement(hpProduct, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return hpProduct.isDisplayed();
	}
	
	public String getNoProductMessage() {
		return elementUtils.getTextFromElement(noProductMessage, CommonUtils.EXPLICITWAIT_BASIC_TIME);
		//return noProductMessage.getText();
	}
}
