# Web page auditor

A command-line tool that opens a page in a real browser with Selenium and reports common HTML and layout problems. Started as the final project of a university software testing course and later restructured.

## Checks

| Check | Reports |
|---|---|
| `image-link` | links that open a bare image file |
| `deprecated-attribute` | attributes that are obsolete for the element they are on |
| `meta-refresh` | `<meta http-equiv="refresh">` |
| `inline-style` | `style="…"` on elements |
| `ambiguous-link` | links with the same text that lead to different pages |
| `overlap` | form controls that cover each other, at five window sizes |

## Run

Requires JDK 17+, Maven, and Chrome or Firefox. Selenium Manager takes care of the browser driver.

```bash
mvn verify
java -jar target/web-audit-1.0.0.jar https://example.com
java -jar target/web-audit-1.0.0.jar https://example.com chrome firefox
```

Exit codes: `0` nothing found, `1` findings reported, `2` wrong usage or the browser failed. That makes it usable as a CI step.

## Add a check

Implement `PageCheck` and add it to `PageAuditor.withAllChecks()`:

```java
public final class MissingAltCheck implements PageCheck {
    public String name() { return "missing-alt"; }

    public List<Finding> run(WebDriver driver) {
        return driver.findElements(By.cssSelector("img:not([alt])")).stream()
                .map(img -> finding("No alt text on " + Elements.describe(img)))
                .toList();
    }
}
```

## Tests

`mvn test` runs every check in headless Chrome against small local pages: one with each problem, one clean page that must produce no findings, and the two pages from the original assignment.
