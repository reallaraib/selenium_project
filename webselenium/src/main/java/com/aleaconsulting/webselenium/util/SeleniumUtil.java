package com.aleaconsulting.webselenium.util;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumUtil {

    public static final String LINK_URL = "https://mici.iadb.org/en/cases";

    public static List<Map<String, String>> fetchData() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        List<Map<String, String>> list = new ArrayList<>();

        try {
            driver.get(LINK_URL);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(45));

            // Wait until at least one card component is present
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("progress-card-component")));
            
            List<WebElement> cards = driver.findElements(By.tagName("progress-card-component"));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            for (WebElement card : cards) {
                try {
                    // Accessing the internal Shadow Root directly
                    // Span contains case number, H2 contains title
                    String caseNumber = (String) js.executeScript(
                        "return arguments[0].shadowRoot.querySelector('span.text-2xl')?.innerText.trim();", card);
                    
                    String title = (String) js.executeScript(
                        "return arguments[0].shadowRoot.querySelector('h2.card-title')?.innerText.trim();", card);

                    if (caseNumber != null && title != null) {
                        Map<String, String> map = new HashMap<>();
                        map.put("caseNumber", caseNumber);
                        map.put("title", title);
                        list.add(map);
                    }
                } catch (Exception e) {
                    continue; // Skip malformed elements
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
        return list;
    }
}