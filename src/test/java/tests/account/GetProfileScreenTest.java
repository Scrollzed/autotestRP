package tests.account;

import mobile.helper.TestDescription;
import mobile.screens.LoginScreen;
import mobile.screens.RusspassHomeScreen;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.BaseTest;
import static mobile.enums.LoginTitle.LOGIN_TITLE;

public class GetProfileScreenTest extends BaseTest {

    @Test
    @DisplayName("login open")
    @TestDescription("apply notify, open login screen")
    public void getLoginScreenTest(){
        RusspassHomeScreen russpassHomeScreen = new RusspassHomeScreen(driver);
        russpassHomeScreen
                .applyNotify()
                .clickProfile()
                .verifyLoginScreenOpened(LOGIN_TITLE);
    }
}
