package com.example.adherencebackend;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ApiTestUtil {

    public static void executeApiCall(WebDriver driver, String endpoint, String method,
                                      String body, String resultElementId) {
        String script = String.format(
                "fetch('%s', {" +
                        "  method: '%s'," +
                        "  headers: { 'Content-Type': 'application/json' }," +
                        "  body: %s" +
                        "})" +
                        ".then(response => response.json())" +
                        ".then(data => {" +
                        "  document.getElementById('%s').textContent = JSON.stringify(data, null, 2);" +
                        "})" +
                        ".catch(error => {" +
                        "  document.getElementById('%s').textContent = 'Error: ' + error;" +
                        "});",
                endpoint, method, body, resultElementId, resultElementId
        );

        ((JavascriptExecutor) driver).executeScript(script);
    }

    public static void waitForElementText(WebDriver driver, WebElement element,
                                          String expectedText, int timeoutSeconds) {
        long endTime = System.currentTimeMillis() + (timeoutSeconds * 1000);
        while (System.currentTimeMillis() < endTime) {
            if (element.getText().contains(expectedText)) {
                return;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}