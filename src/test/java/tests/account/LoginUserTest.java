package tests.account;

import mobile.helper.TestDescription;
import mobile.screens.RusspassHomeScreen;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

public class LoginUserTest extends BaseTest {
    @Test
    @Tag("acceptanceTest")
    @DisplayName("Login test")
    @TestDescription("Allow notify, click profile, send value to email, send value to password, click login")
    public void loginTestUser() {
        RusspassHomeScreen russpassHomeScreen = new RusspassHomeScreen(driver);
        russpassHomeScreen.applyNotify().clickProfile().loginOldUser();

    }
}
