package com.hamed.webaudit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/** Supported browsers. Selenium Manager finds or downloads the matching driver. */
public enum Browser {
    CHROME {
        @Override
        public WebDriver start() {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            // Chrome refuses to start its sandbox as root, which is common in containers.
            if ("root".equals(System.getProperty("user.name"))) options.addArguments("--no-sandbox");
            return new ChromeDriver(options);
        }
    },
    FIREFOX {
        @Override
        public WebDriver start() {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("-headless");
            return new FirefoxDriver(options);
        }
    };

    /** Starts a headless session; the caller must quit it. */
    public abstract WebDriver start();
}
