package com.example.adherencebackend;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DoctorControllerSeleniumTest extends SeleniumTestConfig {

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
    @DisplayName("Test d'ajout d'un médecin")
    public void testAddDoctor() throws Exception {
        driver.get(baseUrl + "/test/doctor-test.html");

        driver.findElement(By.id("doctor-username")).sendKeys("dr.smith");
        driver.findElement(By.id("doctor-password")).sendKeys("password123");
        driver.findElement(By.id("doctor-fullname")).sendKeys("Dr. John Smith");
        driver.findElement(By.id("doctor-specialty")).sendKeys("Cardiology");

        driver.findElement(By.id("add-doctor-submit")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("add-doctor-response")
        ));

        assertTrue(responseDiv.getText().contains("Cardiology"));
    }

    @Test
    @Order(2)
    @DisplayName("Test de recherche de médecins")
    public void testSearchDoctors() throws Exception {
        driver.get(baseUrl + "/test/doctor-test.html");

        driver.findElement(By.id("search-doctor-input")).sendKeys("Smith");
        driver.findElement(By.id("specialty-filter")).sendKeys("Cardiology");
        driver.findElement(By.id("search-doctor-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("search-doctors-response")
        ));

        assertFalse(responseDiv.getText().isEmpty());
    }

    @Test
    @Order(3)
    @DisplayName("Test de suppression d'un médecin")
    public void testDeleteDoctor() throws Exception {
        driver.get(baseUrl + "/test/doctor-test.html");

        // Supposons que nous avons un médecin avec ID 1
        driver.findElement(By.id("delete-doctor-id")).sendKeys("1");
        driver.findElement(By.id("delete-doctor-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("delete-doctor-response")
        ));

        // Vérifier que la suppression a réussi (204 No Content)
        assertTrue(responseDiv.getText().contains("204") ||
                responseDiv.getText().contains("success"));
    }
}