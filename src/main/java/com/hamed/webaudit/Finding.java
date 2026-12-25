package com.hamed.webaudit;

/** One problem found on a page. */
public record Finding(String check, String message) {
    @Override
    public String toString() {
        return "[" + check + "] " + message;
    }
}
