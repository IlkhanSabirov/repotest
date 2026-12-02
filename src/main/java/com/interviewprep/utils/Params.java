package com.interviewprep.utils;

public final class Params {
    private Params() {
    }

    public static Long parseLong(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
