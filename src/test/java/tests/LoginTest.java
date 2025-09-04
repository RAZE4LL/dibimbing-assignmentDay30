package tests;

import base.BaseTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import listeners.TestListener;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {
        System.out.println("Open URL: " + driver.getCurrentUrl());
    }
}

