package com.hamed.webaudit.checks;

import com.hamed.webaudit.Elements;
import com.hamed.webaudit.Finding;
import com.hamed.webaudit.PageCheck;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.regex.Pattern;

/** Links that open a bare image file instead of a page. */
public final class ImageLinkCheck implements PageCheck {
    private static final Pattern IMAGE =
            Pattern.compile("\\.(jpe?g|png|gif|svg|webp|bmp|ico)([?#].*)?$", Pattern.CASE_INSENSITIVE);

    @Override
    public String name() {
        return "image-link";
    }

    @Override
    public List<Finding> run(WebDriver driver) {
        return driver.findElements(By.cssSelector("a[href], area[href]")).stream()
                .filter(link -> IMAGE.matcher(link.getDomAttribute("href")).find())
                .map(link -> finding("Link opens an image file: " + Elements.describe(link)))
                .toList();
    }
}
