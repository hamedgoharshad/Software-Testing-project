package com.hamed.webaudit.checks;

import org.junit.Test;
import org.openqa.selenium.Rectangle;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class OverlapCheckTest {
    // Rectangle(x, y, height, width)
    private final Rectangle base = new Rectangle(10, 10, 20, 100);

    @Test
    public void detectsPartialAndFullOverlap() {
        assertTrue(OverlapCheck.overlap(base, new Rectangle(50, 20, 20, 100)));
        assertTrue(OverlapCheck.overlap(base, new Rectangle(20, 12, 2, 2)));
    }

    @Test
    public void touchingOrSeparateAreasDoNotOverlap() {
        assertFalse(OverlapCheck.overlap(base, new Rectangle(110, 10, 20, 100)));
        assertFalse(OverlapCheck.overlap(base, new Rectangle(10, 30, 20, 100)));
        assertFalse(OverlapCheck.overlap(base, new Rectangle(500, 500, 20, 100)));
    }
}
