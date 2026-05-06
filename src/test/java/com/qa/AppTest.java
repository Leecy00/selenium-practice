package com.qa;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Test;
import org.junit.After;
import org.junit.Before;
import static org.junit.Assert.*;

public class AppTest {

    WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void testLogin() {
        // 1. 사이트 접속
        driver.get("https://www.saucedemo.com");

        // 2. ID 입력
        WebElement idField = driver.findElement(By.id("user-name"));
        idField.sendKeys("standard_user");

        // 3. PW 입력
        WebElement pwField = driver.findElement(By.id("password"));
        pwField.sendKeys("secret_sauce");

        // 4. 로그인 버튼 클릭
        WebElement loginBtn = driver.findElement(By.id("login-button"));
        loginBtn.click();

        // 5. 로그인 성공 확인
        String url = driver.getCurrentUrl();
        assertTrue("로그인 실패", url.contains("inventory"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}