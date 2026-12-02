package com.interviewprep.utils;

import javax.servlet.http.HttpServletRequest;

public final class Flash {
    private Flash() {
    }

    public static void success(HttpServletRequest request, String text) {
        request.getSession().setAttribute("flashSuccess", text);
    }

    public static void error(HttpServletRequest request, String text) {
        request.getSession().setAttribute("flashError", text);
    }
}
