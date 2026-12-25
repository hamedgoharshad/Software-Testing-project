package com.hamed.webaudit;

import org.openqa.selenium.WebElement;

/** Short, readable descriptions of elements for reports. */
public final class Elements {
    private Elements() {
    }

    public static String describe(WebElement element) {
        StringBuilder text = new StringBuilder("<").append(element.getTagName());
        for (String attribute : new String[]{"id", "name", "href", "src"}) {
            String value = element.getDomAttribute(attribute);
            if (value != null && !value.isEmpty()) {
                text.append(' ').append(attribute).append("=\"").append(value).append('"');
            }
        }
        return text.append('>').toString();
    }
}
