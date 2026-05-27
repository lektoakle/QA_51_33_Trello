package tests;

import dto.User;
import manager.AppManager;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.PropertiesReader;
import static utils.PropertiesReader.*;

public class LoginTests extends AppManager {


    @Test
    public void loginPositiveTest() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password(getProperty("base.properties", "password"))
                .build();

        System.out.println(user);
        new HomePage(getDriver()).clickBtnLogin();
        new LoginPage(getDriver()).login(user);


    }
}
