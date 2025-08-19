package com.sg.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public LoginPage clickBuildForFree() {
        page.locator("header button:has-text('Build for free'):visible").first().click();

        return new LoginPage(page);
    }
}
