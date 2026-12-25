package com.hamed.webaudit.checks;

import com.hamed.webaudit.Finding;
import com.hamed.webaudit.PageCheck;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/** {@code <meta http-equiv="refresh">} reloads or redirects without the user's control. */
public final class MetaRefreshCheck implements PageCheck {
    @Override
    public String name() {
        return "meta-refresh";
    }

    @Override
    public List<Finding> run(WebDriver driver) {
        return driver.findElements(By.cssSelector("meta[http-equiv='refresh' i]")).stream()
                .map(meta -> finding("Page refreshes itself, content=\"" + meta.getDomAttribute("content") + "\""))
                .toList();
    }
}
