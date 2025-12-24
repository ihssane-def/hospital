package com.example.adherencebackend;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AuthControllerSeleniumTest extends SeleniumTestConfig {

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        setupDriver();
    }

    @AfterEach
    public void tearDown() {
        teardownDriver();
    }

    @Test
    @Order(1)
    @DisplayName("Test d'inscription d'un utilisateur")
    public void testRegisterUser() throws Exception {
        // Naviguer vers une page de test API (vous devrez créer une page HTML de test)
        driver.get(baseUrl + "/test/auth-test.html");

        // Remplir le formulaire d'inscription
        WebElement usernameInput = driver.findElement(By.id("register-username"));
        WebElement passwordInput = driver.findElement(By.id("register-password"));
        WebElement roleSelect = driver.findElement(By.id("register-role"));
        WebElement submitButton = driver.findElement(By.id("register-submit"));

        usernameInput.sendKeys("testdoctor");
        passwordInput.sendKeys("password123");
        roleSelect.sendKeys("DOCTOR");
        submitButton.click();

        // Attendre la réponse
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("register-response")));

        assertTrue(responseDiv.getText().contains("DOCTOR") ||
                responseDiv.getText().contains("success"));
    }

    @Test
    @Order(2)
    @DisplayName("Test de connexion utilisateur")
    public void testLoginUser() throws Exception {
        driver.get(baseUrl + "/test/auth-test.html");

        // Remplir le formulaire de connexion
        WebElement usernameInput = driver.findElement(By.id("login-username"));
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        WebElement submitButton = driver.findElement(By.id("login-submit"));

        usernameInput.sendKeys("testdoctor");
        passwordInput.sendKeys("password123");
        submitButton.click();

        // Vérifier la réponse
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-response")));

        String responseText = responseDiv.getText();
        assertTrue(responseText.contains("true") &&
                responseText.contains("DOCTOR") &&
                responseText.contains("id"));
    }

    @Test
    @Order(3)
    @DisplayName("Test de connexion échouée")
    public void testLoginFailed() throws Exception {
        driver.get(baseUrl + "/test/auth-test.html");

        WebElement usernameInput = driver.findElement(By.id("login-username"));
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        WebElement submitButton = driver.findElement(By.id("login-submit"));

        usernameInput.sendKeys("wronguser");
        passwordInput.sendKeys("wrongpass");
        submitButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-response")));

        assertTrue(responseDiv.getText().contains("false"));
    }
}