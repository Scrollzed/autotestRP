package mobile.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import mobile.locators.RusspassHomeLocators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

@Slf4j
@Setter
public class RusspassHomeScreen extends BaseScreen{
    public RusspassHomeScreen(AppiumDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public RusspassHomeScreen applyNotify() {
        int xCoordinate = 540;
        int yCoordinate = 1260;

        tapByCoordinates(xCoordinate,yCoordinate);
        log.info("Notifications: allowed");
        return new RusspassHomeScreen(driver);

    }

    @AndroidFindBy(xpath = RusspassHomeLocators.CLICK_PROFILE_ICON)
    private WebElement clickProfileIcon;

    public LoginScreen clickProfile() {
        waitUntilElementsIsVisible(clickProfileIcon);
        clickProfileIcon.click();
        log.info("Profile icon: clicked");
        return new LoginScreen(driver);
    }
}
