package com.hamed.webaudit.checks;

import com.hamed.webaudit.Elements;
import com.hamed.webaudit.Finding;
import com.hamed.webaudit.PageCheck;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/** Form controls that cover each other at common window sizes. */
public final class OverlapCheck implements PageCheck {
    private static final List<Dimension> SIZES = List.of(
            new Dimension(800, 600),
            new Dimension(1024, 768),
            new Dimension(1448, 1072),
            new Dimension(1600, 1200),
            new Dimension(2048, 1536));

    @Override
    public String name() {
        return "overlap";
    }

    @Override
    public List<Finding> run(WebDriver driver) {
        List<Finding> findings = new ArrayList<>();
        for (Dimension size : SIZES) {
            driver.manage().window().setSize(size);
            List<WebElement> controls = driver.findElements(By.cssSelector("input, select, textarea, button"))
                    .stream().filter(WebElement::isDisplayed).toList();
            List<Rectangle> areas = controls.stream().map(WebElement::getRect).toList();
            for (int i = 0; i < controls.size(); i++) {
                for (int j = i + 1; j < controls.size(); j++) {
                    if (overlap(areas.get(i), areas.get(j))) {
                        findings.add(finding("%s and %s overlap at %dx%d".formatted(
                                Elements.describe(controls.get(i)), Elements.describe(controls.get(j)),
                                size.getWidth(), size.getHeight())));
                    }
                }
            }
        }
        return findings;
    }

    /** True when the two areas share at least one pixel; touching edges do not count. */
    static boolean overlap(Rectangle a, Rectangle b) {
        return a.getX() < b.getX() + b.getWidth() && b.getX() < a.getX() + a.getWidth()
                && a.getY() < b.getY() + b.getHeight() && b.getY() < a.getY() + a.getHeight();
    }
}
