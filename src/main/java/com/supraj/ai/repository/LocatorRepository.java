package com.supraj.ai.repository;

import java.util.HashMap;
import java.util.Map;

public class LocatorRepository {

    private static final Map<String, String> locators = new HashMap<>();

    static {

        locators.put("email",
                "By.id(\"email\")");

        locators.put("password",
                "By.id(\"password\")");

        locators.put("login",
                "By.id(\"loginBtn\")");

        locators.put("dashboard",
                "By.id(\"dashboard\")");

    }

    public static String getLocator(String keyword) {

        return locators.get(keyword.toLowerCase());

    }

}