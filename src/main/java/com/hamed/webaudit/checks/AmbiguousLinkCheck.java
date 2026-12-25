package com.hamed.webaudit.checks;

import com.hamed.webaudit.Finding;
import com.hamed.webaudit.PageCheck;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** Links that read the same but lead to different places. */
public final class AmbiguousLinkCheck implements PageCheck {
    @Override
    public String name() {
        return "ambiguous-link";
    }

    @Override
    public List<Finding> run(WebDriver driver) {
        Map<String, Set<String>> targetsByText = new LinkedHashMap<>();
        driver.findElements(By.cssSelector("a[href]")).forEach(link -> {
            String text = link.getText().trim();
            if (!text.isEmpty()) {
                targetsByText.computeIfAbsent(text, key -> new TreeSet<>()).add(link.getDomProperty("href"));
            }
        });
        return targetsByText.entrySet().stream()
                .filter(entry -> entry.getValue().size() > 1)
                .map(entry -> finding("\"" + entry.getKey() + "\" leads to different pages: "
                        + String.join(", ", entry.getValue())))
                .toList();
    }
}
