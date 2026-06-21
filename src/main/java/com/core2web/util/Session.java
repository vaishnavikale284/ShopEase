package com.core2web.util;

public class Session {
    private static String businessId;

    public static void setBusinessId(String id) {
        businessId = id;
    }

    public static String getBusinessId() {
        return businessId;
    }

    public static void clear() {
        businessId = null;
    }
}


