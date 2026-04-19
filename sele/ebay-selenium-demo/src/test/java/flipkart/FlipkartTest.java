package flipkart;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;

public class FlipkartTest {

    private WebDriver driver;
    private FlipkartSearchPage searchPage;

    private static final String BASE_URL = "https://www.flipkart.com";
    private static final String SEARCH_KEYWORD = "wireless headphones";

    // ─── Setup / Teardown ─────────────────────────────────────────────

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Safari/537.36");
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        searchPage = new FlipkartSearchPage(driver);
        System.out.println("✔ Browser launched.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("✔ Browser closed.");
    }

    // ─── Test 1: Launch Flipkart ──────────────────────────────────────

    @Test(priority = 1)
    public void testLaunchFlipkart() {
        driver.get(BASE_URL);
        searchPage.waitForHomePageLoad();
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Online Shopping"), "Home page title mismatch. Got: " + title);
        System.out.println("✔ T1 PASSED — Flipkart home loaded. Title: " + title);
    }

    // ─── Test 2: Search for a product ────────────────────────────────

    @Test(priority = 2)
    public void testSearchProduct() {
        searchPage.searchFor(SEARCH_KEYWORD);

        Assert.assertTrue(
            searchPage.areResultsDisplayed(),
            "No results found for: " + SEARCH_KEYWORD
        );
        System.out.println("✔ T2 PASSED — Search results loaded for: " + SEARCH_KEYWORD);
    }

    // ─── Test 3: Sort results by price low to high ────────────────────

    @Test(priority = 3)
    public void testSortByPrice() {
        searchPage.sortByPriceLowToHigh();

        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("sort=price_asc"), "Sort param missing in URL: " + url);
        System.out.println("✔ T3 PASSED — Results sorted by price (low to high). URL: " + url);
    }

    // ——— End of Tests ———
}
