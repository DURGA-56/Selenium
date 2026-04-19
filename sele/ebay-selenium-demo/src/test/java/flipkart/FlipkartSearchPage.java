package flipkart;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class FlipkartSearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators

    private final By loginModalClose = By.cssSelector("button._2KpZ6l._2doB4z");
    private final By searchBox      = By.name("q");
    private final By searchButton   = By.cssSelector("button[type='submit']");
    private final By resultItems    = By.cssSelector("a.GnxRXv");

    // Constructor

    public FlipkartSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Actions

    public void waitForHomePageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        closeLoginPopupIfPresent();
    }

    public void closeLoginPopupIfPresent() {
        try {
            WebElement close = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(loginModalClose));
            close.click();
        } catch (Exception ignored) {
            // Popup not present, continue.
        }
    }

    public void searchFor(String keyword) {
        closeLoginPopupIfPresent();
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.clear();
        box.sendKeys(keyword, Keys.ENTER);
    }

    public boolean areResultsDisplayed() {
        List<WebElement> results = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(resultItems)
        );
        return !results.isEmpty();
    }

    public void sortByPriceLowToHigh() {
        try {
            String url = driver.getCurrentUrl();
            if (url.contains("sort=price_asc")) {
                return;
            }
            if (url.contains("sort=")) {
                url = url.replaceAll("sort=[^&]*", "sort=price_asc");
            } else if (url.contains("?")) {
                url = url + "&sort=price_asc";
            } else {
                url = url + "?sort=price_asc";
            }
            driver.get(url);
            wait.until(ExpectedConditions.urlContains("sort=price_asc"));
        } catch (Exception e) {
            throw new RuntimeException("Unable to sort Flipkart results by price low to high", e);
        }
    }
}
