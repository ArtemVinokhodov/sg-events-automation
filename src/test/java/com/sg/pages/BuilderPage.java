package com.sg.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;


public class BuilderPage {
    private final Page page;

    public BuilderPage(Page page) {
        this.page = page;
    }

    public BuilderPage waitForCanvas() {
        page.frameLocator("iframe")
                .locator("#unity-app-canvas")
                .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return this;
    }

    public void logout() {
        page.locator("header button:has(img[alt='Avatar image'])").first().click();
        page.locator("text=Log Out").click();
    }

}
