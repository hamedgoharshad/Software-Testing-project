package com.hamed.webaudit;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** Runs the real checks in a real headless Chrome against small local pages. */
public class PageAuditorTest {
    private static WebDriver driver;

    @BeforeClass
    public static void startBrowser() {
        driver = Browser.CHROME.start();
    }

    @AfterClass
    public static void stopBrowser() {
        if (driver != null) driver.quit();
    }

    @Test
    public void cleanPageHasNoFindings() {
        assertEquals(List.of(), audit("clean.html"));
    }

    @Test
    public void everyProblemIsReportedExactlyOnce() {
        List<Finding> findings = audit("problems.html");
        assertEquals(findings.toString(),
                List.of("image-link", "deprecated-attribute", "deprecated-attribute",
                        "meta-refresh", "inline-style", "ambiguous-link"),
                findings.stream().map(Finding::check).toList());
        assertTrue(findings.get(0).message().contains("cat.PNG"));
        assertTrue(findings.get(1).message().contains("'align' on <h1"));
        assertTrue(findings.get(2).message().contains("'bgcolor' on <table"));
        assertTrue(findings.get(5).message().contains("Read more"));
    }

    @Test
    public void overlapIsReportedOncePerPairAndSize() {
        List<Finding> findings = audit("overlap.html");
        assertEquals(findings.toString(), 5, findings.size());
        assertTrue(findings.stream().allMatch(f -> f.message().contains("id=\"a\"") && f.message().contains("id=\"b\"")));
    }

    @Test
    public void originalAssignmentPagesAreAudited() {
        for (String page : List.of("sample1.htm", "sample2.htm")) {
            assertTrue(page, audit(page).stream().anyMatch(f -> f.check().equals("inline-style")));
        }
    }

    private static List<Finding> audit(String page) {
        String url = PageAuditorTest.class.getResource("/pages/" + page).toString();
        return PageAuditor.withAllChecks().audit(driver, url);
    }
}
