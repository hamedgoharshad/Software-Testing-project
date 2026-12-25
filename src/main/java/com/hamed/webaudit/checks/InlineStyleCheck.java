package com.hamed.webaudit.checks;

import com.hamed.webaudit.Elements;
import com.hamed.webaudit.Finding;
import com.hamed.webaudit.PageCheck;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/** Elements styled inline instead of through a stylesheet. */
public final class InlineStyleCheck implements PageCheck {
    @Override
    public String name() {
        return "inline-style";
    }

    @Override
    public List<Finding> run(WebDriver driver) {
        return driver.findElements(By.cssSelector("[style]")).stream()
                .map(element -> finding("Inline style on " + Elements.describe(element)))
                .toList();
    }
}
