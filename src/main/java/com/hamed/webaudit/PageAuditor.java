package com.hamed.webaudit;

import com.hamed.webaudit.checks.AmbiguousLinkCheck;
import com.hamed.webaudit.checks.DeprecatedAttributeCheck;
import com.hamed.webaudit.checks.ImageLinkCheck;
import com.hamed.webaudit.checks.InlineStyleCheck;
import com.hamed.webaudit.checks.MetaRefreshCheck;
import com.hamed.webaudit.checks.OverlapCheck;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

/** Opens a page and runs every check on it. */
public final class PageAuditor {
    private final List<PageCheck> checks;

    public PageAuditor(List<PageCheck> checks) {
        this.checks = List.copyOf(checks);
    }

    public static PageAuditor withAllChecks() {
        return new PageAuditor(List.of(
                new ImageLinkCheck(),
                new DeprecatedAttributeCheck(),
                new MetaRefreshCheck(),
                new InlineStyleCheck(),
                new AmbiguousLinkCheck(),
                // Last, because it resizes the window.
                new OverlapCheck()));
    }

    public List<Finding> audit(WebDriver driver, String url) {
        driver.get(url);
        List<Finding> findings = new ArrayList<>();
        for (PageCheck check : checks) findings.addAll(check.run(driver));
        return findings;
    }
}
