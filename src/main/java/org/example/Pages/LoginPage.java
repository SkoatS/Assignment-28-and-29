package org.example.Pages;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.Core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.Properties;


public class LoginPage extends BasePage {


    private static final Logger log = LogManager.getLogger(LoginPage.class);


    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;


    @FindBy(css = "[data-test='error']")
    private WebElement errorAlert;


    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public void login(String username, String password) {
        log.info("Logging in with username: {}", username);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement userElement = wait.until(ExpectedConditions.visibilityOf(usernameInput));
        usernameInput.clear();
        usernameInput.sendKeys(username);
        log.info("user berhasil yey");
        WebElement passElement = wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
        log.info("user berhasil juga");
        loginButton.click();
        log.info("ini sih GGMU");
    }


    public String getFailedLoginErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(errorAlert));
        return errorAlert.getText().trim();
    }


    public boolean isErrorMessageDisplayed(Properties config) {
        String expectedErrorMessage = config.getProperty("errorMessage");
        String actualErrorMessage = this.getFailedLoginErrorMessage();
        return actualErrorMessage.contains(expectedErrorMessage);
    }


}

