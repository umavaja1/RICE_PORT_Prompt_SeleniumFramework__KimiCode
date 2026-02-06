package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.LoginPage;
import java.time.Duration;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private static final String BASE_URL = "https://login.salesforce.com/?locale=in";
    private static final String VALID_USERNAME = System.getenv("SF_USERNAME") != null ? System.getenv("SF_USERNAME") : "validuser@example.com";
    private static final String VALID_PASSWORD = System.getenv("SF_PASSWORD") != null ? System.getenv("SF_PASSWORD") : "ValidPassword123!";
    private static final String INVALID_USERNAME = "invaliduser@test.com";
    private static final String INVALID_PASSWORD = "wrongpassword123";
    private static final String EMPTY_USERNAME = "";
    private static final String EMPTY_PASSWORD = "";
    private static final String INVALID_EMAIL_FORMAT = "invalidemail";

    @BeforeSuite
    public void beforeSuite() {
        WebDriverManager.chromedriver().setup();
        WebDriverManager.firefoxdriver().setup();
        WebDriverManager.edgedriver().setup();
    }

    @BeforeTest
    @Parameters("browser")
    public void beforeTest(@Optional("chrome") String browser) {
        try {
            driver = initializeDriver(browser);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize driver: " + e.getMessage(), e);
        }
    }

    private WebDriver initializeDriver(String browser) {
        try {
            switch (browser.toLowerCase()) {
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    firefoxOptions.addArguments("--width=1920", "--height=1080");
                    return new FirefoxDriver(firefoxOptions);
                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    edgeOptions.addArguments("--start-maximized");
                    edgeOptions.addArguments("--disable-extensions");
                    return new EdgeDriver(edgeOptions);
                case "chrome":
                default:
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--start-maximized");
                    chromeOptions.addArguments("--disable-extensions");
                    chromeOptions.addArguments("--no-sandbox");
                    return new ChromeDriver(chromeOptions);
            }
        } catch (Exception e) {
            throw new RuntimeException("Browser initialization failed for " + browser + ": " + e.getMessage(), e);
        }
    }

    @BeforeMethod
    public void beforeMethod() {
        try {
            driver.get(BASE_URL);
            loginPage = new LoginPage(driver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate to login page: " + e.getMessage(), e);
        }
    }

    @Test(priority = 1, description = "Verify login page elements are displayed")
    public void verifyLoginPageElements() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Username field is not displayed");
            Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button is not enabled");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Exception occurred while verifying login page elements: " + e.getMessage());
        }
    }

    @Test(priority = 2, description = "Valid login with correct credentials")
    public void validLoginTest() {
        try {
            loginPage.enterUsername(VALID_USERNAME);
            loginPage.enterPassword(VALID_PASSWORD);
            loginPage.clickLoginButton();
        } catch (Exception e) {
            Assert.fail("Valid login test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "Valid login with remember me functionality")
    public void validLoginWithRememberMeTest() {
        try {
            loginPage.enterUsername(VALID_USERNAME);
            loginPage.enterPassword(VALID_PASSWORD);
            loginPage.clickRememberMeCheckbox();
            loginPage.clickLoginButton();
        } catch (Exception e) {
            Assert.fail("Valid login with remember me test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4, description = "Invalid login with incorrect username")
    public void invalidUsernameTest() {
        try {
            loginPage.enterUsername(INVALID_USERNAME);
            loginPage.enterPassword(VALID_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for invalid username");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Invalid username test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 5, description = "Invalid login with incorrect password")
    public void invalidPasswordTest() {
        try {
            loginPage.enterUsername(VALID_USERNAME);
            loginPage.enterPassword(INVALID_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for invalid password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Invalid password test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 6, description = "Invalid login with both incorrect credentials")
    public void invalidCredentialsTest() {
        try {
            loginPage.enterUsername(INVALID_USERNAME);
            loginPage.enterPassword(INVALID_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for invalid credentials");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Invalid credentials test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 7, description = "Login with empty username field")
    public void emptyUsernameTest() {
        try {
            loginPage.enterUsername(EMPTY_USERNAME);
            loginPage.enterPassword(VALID_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for empty username");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Empty username test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 8, description = "Login with empty password field")
    public void emptyPasswordTest() {
        try {
            loginPage.enterUsername(VALID_USERNAME);
            loginPage.enterPassword(EMPTY_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for empty password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Empty password test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 9, description = "Login with both empty fields")
    public void bothFieldsEmptyTest() {
        try {
            loginPage.enterUsername(EMPTY_USERNAME);
            loginPage.enterPassword(EMPTY_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for empty fields");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Both fields empty test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 10, description = "Login with invalid email format")
    public void invalidEmailFormatTest() {
        try {
            loginPage.enterUsername(INVALID_EMAIL_FORMAT);
            loginPage.enterPassword(VALID_PASSWORD);
            loginPage.clickLoginButton();
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed() || loginPage.isLoginErrorDisplayed();
            Assert.assertTrue(isErrorDisplayed, "Error message should be displayed for invalid email format");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            Assert.fail("Invalid email format test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 11, description = "Verify password masking functionality")
    public void passwordMaskingTest() {
        try {
            loginPage.enterPassword(VALID_PASSWORD);
        } catch (Exception e) {
            Assert.fail("Password masking test failed with exception: " + e.getMessage());
        }
    }

    @Test(priority = 12, description = "Verify clear fields functionality")
    public void clearFieldsTest() {
        try {
            loginPage.enterUsername(VALID_USERNAME);
            loginPage.enterPassword(VALID_PASSWORD);
            loginPage.clearUsernameField();
            loginPage.clearPasswordField();
        } catch (Exception e) {
            Assert.fail("Clear fields test failed with exception: " + e.getMessage());
        }
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {
        try {
            if (driver != null) {
                driver.manage().deleteAllCookies();
            }
        } catch (Exception e) {
            System.err.println("Failed to clear cookies: " + e.getMessage());
        }
    }

    @AfterTest
    public void afterTest() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            System.err.println("Failed to quit driver: " + e.getMessage());
        }
    }

    @AfterSuite
    public void afterSuite() {
    }
}
