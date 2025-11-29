package mobile.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobile.enums.LoginTitle;
import mobile.helper.Helper;
import mobile.locators.RusspassLoginLocators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginScreen extends BaseScreen{
    private static final Logger log = LoggerFactory.getLogger(LoginScreen.class);

    public LoginScreen(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void verifyLoginScreenOpened(LoginTitle loginTitle){
        assertThat(Helper.isTextOnScreen(loginTitle.getValue()))
                .as("Check if the text '%s' visible on screen")
                .isTrue();

        log.info("Verified '{}' text is visible", loginTitle.getValue());
    }

    @AndroidFindBy(xpath = RusspassLoginLocators.SEND_VALUE_EMAIL)
    private WebElement sendValueButton;

    public LoginScreen sendValueEmail() {
        waitUntilElementsIsVisible(sendValueButton);
        sendValueButton.sendKeys("bara@bere.com");
        log.info("Send keys to email: succesfully");
        return this;
    }

    @AndroidFindBy(xpath = RusspassLoginLocators.CONTINUE_BUTTON)
    private WebElement continueButton;

    public void continueButtonClick(){
        waitUntilElementsIsVisible(continueButton);
        continueButton.click();
    }

    public LoginScreen loginOldUser() {
    sendValueEmail().continueButtonClick();
    return this;
    }
}