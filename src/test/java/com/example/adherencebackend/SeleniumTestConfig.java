package com.example.adherencebackend;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import java.time.Duration;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public abstract class SeleniumTestConfig {

    @LocalServerPort
    protected int port;

    protected WebDriver driver;
    protected String baseUrl;

    protected void setupDriver() {
        System.out.println("=== SETTING UP SELENIUM DRIVER ===");
        System.out.println("Spring Boot port: " + port);

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        baseUrl = "http://localhost:" + port;
        System.out.println("Base URL: " + baseUrl);
        System.out.println("Driver setup complete");
    }

    protected void teardownDriver() {
        if (driver != null) {
            System.out.println("Tearing down driver...");
            try {
                driver.quit();
                System.out.println("Driver closed successfully");
            } catch (Exception e) {
                System.err.println("Error closing driver: " + e.getMessage());
            }
        }
    }

    protected String getApiUrl(String endpoint) {
        return baseUrl + endpoint;
    }

    // Ajoutez cette méthode pour vérifier que le port est bien injecté
    protected void checkPortInjection() {
        if (port == 0) {
            System.err.println("WARNING: Port is 0! Injection may have failed.");
        } else {
            System.out.println("Port successfully injected: " + port);
        }
    }
}