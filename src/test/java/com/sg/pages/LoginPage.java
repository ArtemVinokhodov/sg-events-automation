package com.sg.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public BuilderPage login(String email, String password) {
        page.fill("input[placeholder='Enter your email or phone number']", email);
        page.fill("input[type='password']", password);
        page.click("button[type='submit']");
        page.locator("[data-state='open'] button:has-text('OK')").click();
        return new BuilderPage(page);
    }
}
