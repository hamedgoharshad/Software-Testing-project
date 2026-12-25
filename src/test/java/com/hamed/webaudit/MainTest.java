package com.hamed.webaudit;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MainTest {
    @Test
    public void validatesUrls() {
        assertTrue(Main.isValidUrl("https://example.com/a?b=c"));
        assertTrue(Main.isValidUrl("file:///tmp/page.html"));
        assertFalse(Main.isValidUrl("example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("not a url"));
    }

    @Test
    public void wrongUsageDoesNotStartABrowser() {
        assertEquals(2, Main.run(new String[0]));
        assertEquals(2, Main.run(new String[]{"https://example.com", "netscape"}));
    }
}
