package com.hamed.webaudit.checks;

import com.hamed.webaudit.Elements;
import com.hamed.webaudit.Finding;
import com.hamed.webaudit.PageCheck;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Attributes that the HTML standard lists as obsolete for the element they are used on. */
public final class DeprecatedAttributeCheck implements PageCheck {
    @Override
    public String name() {
        return "deprecated-attribute";
    }

    @Override
    public List<Finding> run(WebDriver driver) {
        List<Finding> findings = new ArrayList<>();
        TAGS_BY_ATTRIBUTE.forEach((attribute, tags) -> {
            String selector = tags.stream()
                    .map(tag -> tag + "[" + attribute + "]")
                    .collect(Collectors.joining(", "));
            driver.findElements(By.cssSelector(selector)).forEach(element ->
                    findings.add(finding("Obsolete attribute '" + attribute + "' on " + Elements.describe(element))));
        });
        return findings;
    }

    private static final Map<String, List<String>> TAGS_BY_ATTRIBUTE = new TreeMap<>(Map.ofEntries(
            Map.entry("accept", List.of("form")),
            Map.entry("align", List.of("caption", "col", "div", "embed", "h1", "h2", "h3", "h4", "h5", "h6", "hr", "iframe", "img", "input", "legend", "object", "p", "table", "tbody", "td", "tfoot", "th", "thead", "tr")),
            Map.entry("alink", List.of("body")),
            Map.entry("allowtransparency", List.of("iframe")),
            Map.entry("archive", List.of("object")),
            Map.entry("axis", List.of("td", "th")),
            Map.entry("background", List.of("body", "table", "tbody", "td", "tfoot", "th", "thead", "tr")),
            Map.entry("bgcolor", List.of("body", "table", "td", "th", "tr")),
            Map.entry("bordercolor", List.of("table")),
            Map.entry("bottommargin", List.of("body")),
            Map.entry("cellpadding", List.of("table")),
            Map.entry("cellspacing", List.of("table")),
            Map.entry("char", List.of("col", "tbody", "td", "tfoot", "th", "thead", "tr")),
            Map.entry("charoff", List.of("col", "tbody", "td", "tfoot", "th", "thead", "tr")),
            Map.entry("charset", List.of("a", "link")),
            Map.entry("classid", List.of("object")),
            Map.entry("clear", List.of("br")),
            Map.entry("code", List.of("object")),
            Map.entry("codebase", List.of("object")),
            Map.entry("codetype", List.of("object")),
            Map.entry("color", List.of("hr")),
            Map.entry("compact", List.of("dl", "ol", "ul")),
            Map.entry("coords", List.of("a")),
            Map.entry("datafld", List.of("a", "applet", "button", "div", "fieldset", "frame", "iframe", "img", "input", "label", "legend", "marquee", "object", "param", "select", "span", "textarea")),
            Map.entry("dataformatas", List.of("button", "div", "input", "label", "legend", "marquee", "object", "option", "select", "span", "table")),
            Map.entry("datapagesize", List.of("table")),
            Map.entry("datasrc", List.of("a", "applet", "button", "div", "frame", "iframe", "img", "input", "label", "legend", "marquee", "object", "option", "select", "span", "table", "textarea")),
            Map.entry("declare", List.of("object")),
            Map.entry("event", List.of("script")),
            Map.entry("for", List.of("script")),
            Map.entry("frame", List.of("table")),
            Map.entry("frameborder", List.of("iframe")),
            Map.entry("height", List.of("td", "th")),
            Map.entry("hspace", List.of("embed", "iframe", "img", "input", "object")),
            Map.entry("ismap", List.of("input")),
            Map.entry("language", List.of("script")),
            Map.entry("leftmargin", List.of("body")),
            Map.entry("link", List.of("body")),
            Map.entry("lowsrc", List.of("img")),
            Map.entry("marginheight", List.of("body", "iframe")),
            Map.entry("marginwidth", List.of("body", "iframe")),
            Map.entry("methods", List.of("a", "link")),
            Map.entry("name", List.of("a", "embed", "img", "option")),
            Map.entry("nohref", List.of("area")),
            Map.entry("noshade", List.of("hr")),
            Map.entry("nowrap", List.of("td", "th")),
            Map.entry("profile", List.of("head")),
            Map.entry("rightmargin", List.of("body")),
            Map.entry("rules", List.of("table")),
            Map.entry("scheme", List.of("meta")),
            Map.entry("scope", List.of("td")),
            Map.entry("scrolling", List.of("iframe")),
            Map.entry("shape", List.of("a")),
            Map.entry("size", List.of("hr")),
            Map.entry("standby", List.of("object")),
            Map.entry("summary", List.of("table")),
            Map.entry("target", List.of("link")),
            Map.entry("text", List.of("body")),
            Map.entry("topmargin", List.of("body")),
            Map.entry("type", List.of("li", "param", "ul")),
            Map.entry("urn", List.of("a", "link")),
            Map.entry("usemap", List.of("input")),
            Map.entry("valign", List.of("col", "tbody", "td", "tfoot", "th", "thead", "tr")),
            Map.entry("valuetype", List.of("param")),
            Map.entry("version", List.of("html")),
            Map.entry("vlink", List.of("body")),
            Map.entry("vspace", List.of("embed", "iframe", "img", "input", "object")),
            Map.entry("width", List.of("col", "hr", "pre", "table", "td", "th"))
    ));
}
