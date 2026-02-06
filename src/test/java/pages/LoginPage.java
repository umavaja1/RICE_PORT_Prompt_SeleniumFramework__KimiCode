package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@id='username']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@id='rememberUn']")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//div[@class='loginError']")
    private WebElement loginErrorDiv;

    @FindBy(xpath = "//span[@id='idcard-identity']")
    private WebElement rememberedUsername;

    @FindBy(xpath = "//h2[contains(text(),'Home')]")
    private WebElement homePageHeader;

    @FindBy(xpath = "//div[@class='slds-global-header__logo']")
    private WebElement salesforceLogo;

    @FindBy(xpath = "//a[@id='forgot_password_link']")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//a[@id='signup_link']")
    private WebElement signUpLink;

    @FindBy(xpath = "//div[@class='zenText']")
    private WebElement loginPageHeader;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) throws NoSuchElementException, TimeoutException {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(usernameField));
            element.clear();
            element.sendKeys(username);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter username: " + e.getMessage(), e);
        }
    }

    public void enterPassword(String password) throws NoSuchElementException, TimeoutException {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(passwordField));
            element.clear();
            element.sendKeys(password);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter password: " + e.getMessage(), e);
        }
    }

    public void clickLoginButton() throws NoSuchElementException, TimeoutException {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            element.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click login button: " + e.getMessage(), e);
        }
    }

    public void clickRememberMeCheckbox() throws NoSuchElementException, TimeoutException {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(rememberMeCheckbox));
            if (!element.isSelected()) {
                element.click();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click remember me checkbox: " + e.getMessage(), e);
        }
    }

    public void clickForgotPasswordLink() throws NoSuchElementException, TimeoutException {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink));
            element.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click forgot password link: " + e.getMessage(), e);
        }
    }

    public void clickSignUpLink() throws NoSuchElementException, TimeoutException {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(signUpLink));
            element.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click sign up link: " + e.getMessage(), e);
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getErrorMessageText() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return element.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLoginErrorDisplayed() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(loginErrorDiv));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isRememberedUsernameDisplayed() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(rememberedUsername));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getRememberedUsernameText() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(rememberedUsername));
            return element.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isHomePageDisplayed() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(homePageHeader));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(usernameField));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isLoginButtonEnabled() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(loginButton));
            return element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public void performLogin(String username, String password) throws Exception {
        try {
            enterUsername(username);
            enterPassword(password);
            clickLoginButton();
        } catch (Exception e) {
            throw new Exception("Login action failed: " + e.getMessage(), e);
        }
    }

    public void performLoginWithRememberMe(String username, String password) throws Exception {
        try {
            enterUsername(username);
            enterPassword(password);
            clickRememberMeCheckbox();
            clickLoginButton();
        } catch (Exception e) {
            throw new Exception("Login with remember me failed: " + e.getMessage(), e);
        }
    }

    public boolean isSalesforceLogoDisplayed() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(salesforceLogo));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clearUsernameField() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(usernameField));
            element.clear();
        } catch (Exception e) {
            throw new RuntimeException("Failed to clear username field: " + e.getMessage(), e);
        }
    }

    public void clearPasswordField() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(passwordField));
            element.clear();
        } catch (Exception e) {
            throw new RuntimeException("Failed to clear password field: " + e.getMessage(), e);
        }
    }
}
