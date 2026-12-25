package com.hamed.webaudit;

import org.openqa.selenium.WebDriver;

import java.util.List;

/** A single rule that inspects the page currently open in the browser. */
public interface PageCheck {
    String name();

    List<Finding> run(WebDriver driver);

    default Finding finding(String message) {
        return new Finding(name(), message);
    }
}
