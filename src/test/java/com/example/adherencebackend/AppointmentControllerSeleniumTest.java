package com.example.adherencebackend;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AppointmentControllerSeleniumTest extends SeleniumTestConfig {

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
    @DisplayName("Test de création de rendez-vous")
    public void testCreateAppointment() throws Exception {
        driver.get(baseUrl + "/test/appointment-test.html");

        driver.findElement(By.id("appointment-doctor-id")).sendKeys("1");
        driver.findElement(By.id("appointment-patient-id")).sendKeys("1");
        driver.findElement(By.id("appointment-date")).sendKeys("2024-12-25");
        driver.findElement(By.id("appointment-time")).sendKeys("10:00");
        driver.findElement(By.id("appointment-status")).sendKeys("CONFIRMED");

        driver.findElement(By.id("create-appointment-submit")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("create-appointment-response")
        ));

        assertTrue(responseDiv.getText().contains("2024-12-25"));
    }

    @Test
    @Order(2)
    @DisplayName("Test de récupération des rendez-vous par patient")
    public void testGetAppointmentsByPatient() throws Exception {
        driver.get(baseUrl + "/test/appointment-test.html");

        driver.findElement(By.id("patient-id-input")).sendKeys("1");
        driver.findElement(By.id("get-patient-appointments-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-appointments-response")
        ));

        assertFalse(responseDiv.getText().isEmpty());
    }

    @Test
    @Order(3)
    @DisplayName("Test de récupération des rendez-vous par médecin")
    public void testGetAppointmentsByDoctor() throws Exception {
        driver.get(baseUrl + "/test/appointment-test.html");

        driver.findElement(By.id("doctor-id-input")).sendKeys("1");
        driver.findElement(By.id("get-doctor-appointments-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("doctor-appointments-response")
        ));

        assertFalse(responseDiv.getText().isEmpty());
    }
}