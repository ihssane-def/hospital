package com.example.adherencebackend;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PredictionControllerSeleniumTest extends SeleniumTestConfig {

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
    @DisplayName("Test de prédiction avec données brutes")
    public void testPredictWithRawData() throws Exception {
        driver.get(baseUrl + "/test/prediction-test.html");

        // Remplir les données pour la prédiction
        driver.findElement(By.id("prediction-age")).sendKeys("45");
        driver.findElement(By.id("prediction-gender")).sendKeys("Male");
        driver.findElement(By.id("prediction-diagnosis")).sendKeys("Diabetes");
        driver.findElement(By.id("prediction-symptom-severity")).sendKeys("6");
        driver.findElement(By.id("prediction-mood-score")).sendKeys("7");
        driver.findElement(By.id("prediction-sleep-quality")).sendKeys("5");
        driver.findElement(By.id("prediction-physical-activity")).sendKeys("4");
        driver.findElement(By.id("prediction-medication")).sendKeys("Metformin");
        driver.findElement(By.id("prediction-therapy-type")).sendKeys("Medication");
        driver.findElement(By.id("prediction-treatment-start-date")).sendKeys("2024-01-01");
        driver.findElement(By.id("prediction-treatment-duration")).sendKeys("24");
        driver.findElement(By.id("prediction-stress-level")).sendKeys("5");
        driver.findElement(By.id("prediction-outcome")).sendKeys("Adherent");
        driver.findElement(By.id("prediction-ai-emotional-state")).sendKeys("Neutral");

        driver.findElement(By.id("predict-submit")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("prediction-response")
        ));

        String responseText = responseDiv.getText();
        assertTrue(responseText.contains("adherence") ||
                responseText.contains("success"));
    }

    @Test
    @Order(2)
    @DisplayName("Test de prédiction basée sur ID patient")
    public void testPredictFromPatientId() throws Exception {
        driver.get(baseUrl + "/test/prediction-test.html");

        driver.findElement(By.id("patient-id-prediction")).sendKeys("1");
        driver.findElement(By.id("predict-from-patient-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-prediction-response")
        ));

        String responseText = responseDiv.getText();
        assertTrue(responseText.contains("patientId") &&
                responseText.contains("adherence"));
    }

    @Test
    @Order(3)
    @DisplayName("Test du dashboard doctor avec statistiques")
    public void testDoctorDashboardStats() throws Exception {
        driver.get(baseUrl + "/test/doctor-dashboard-test.html");

        driver.findElement(By.id("get-dashboard-stats-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement responseDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("dashboard-stats-response")
        ));

        String responseText = responseDiv.getText();
        assertTrue(responseText.contains("totalPatients") ||
                responseText.contains("avgAdherence"));
    }
}