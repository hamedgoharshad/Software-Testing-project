package com.hamed.webaudit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class Main {
    private static final String USAGE = "Usage: web-audit <url> [chrome|firefox ...]";

    private Main() {
    }

    public static void main(String[] args) {
        System.exit(run(args));
    }

    /** Exit codes: 0 clean page, 1 findings, 2 usage or browser error. */
    static int run(String[] args) {
        if (args.length == 0 || !isValidUrl(args[0])) {
            System.err.println(USAGE);
            return 2;
        }
        List<Browser> browsers = new ArrayList<>();
        try {
            for (int i = 1; i < args.length; i++) browsers.add(Browser.valueOf(args[i].toUpperCase(Locale.ROOT)));
        } catch (IllegalArgumentException e) {
            System.err.println(USAGE);
            return 2;
        }
        if (browsers.isEmpty()) browsers.add(Browser.CHROME);

        boolean clean = true;
        for (Browser browser : browsers) {
            WebDriver driver = null;
            try {
                driver = browser.start();
                List<Finding> findings = PageAuditor.withAllChecks().audit(driver, args[0]);
                System.out.printf("%s: %d finding(s)%n", browser.name().toLowerCase(Locale.ROOT), findings.size());
                findings.forEach(finding -> System.out.println("  " + finding));
                clean &= findings.isEmpty();
            } catch (WebDriverException e) {
                System.err.println(browser + " failed: " + e.getRawMessage());
                return 2;
            } finally {
                if (driver != null) driver.quit();
            }
        }
        return clean ? 0 : 1;
    }

    static boolean isValidUrl(String url) {
        try {
            URI uri = URI.create(url);
            return switch (String.valueOf(uri.getScheme())) {
                case "http", "https" -> uri.getHost() != null;
                case "file" -> uri.getPath() != null;
                default -> false;
            };
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
