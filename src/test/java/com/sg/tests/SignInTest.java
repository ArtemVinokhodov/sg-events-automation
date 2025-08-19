package com.sg.tests;

import com.microsoft.playwright.*;
import com.sg.pages.*;
import org.testng.annotations.*;

public class SignInTest {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    @AfterClass
    public void tearDown() {
        browser.close();
        playwright.close();
    }

    @Test
    public void testSignInAndLogout() {
        String email = "qatestemail2000@gmail.com";
        String password = "z5320E2mOH";

        page.navigate("https://events.shooters.global/");

        new HomePage(page)
                .clickBuildForFree()
                .login(email, password)
                .waitForCanvas()
                .logout();
    }
}
