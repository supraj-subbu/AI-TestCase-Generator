package com.supraj.ai.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SeleniumFileWriter {

    public void save(String seleniumCode) {

        File folder = new File("GeneratedScripts");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        seleniumCode = seleniumCode.trim();

        if (seleniumCode.startsWith("```java")) {
            seleniumCode = seleniumCode.substring(7);
        }

        if (seleniumCode.startsWith("```")) {
            seleniumCode = seleniumCode.substring(3);
        }

        if (seleniumCode.endsWith("```")) {
            seleniumCode = seleniumCode.substring(0,
                    seleniumCode.length() - 3);
        }

        File file = new File(folder, "LoginTest.java");

        try (FileWriter writer = new FileWriter(file)) {

            writer.write(seleniumCode);

            System.out.println("\n====================================");
            System.out.println("✅ AI Selenium generated!");
            System.out.println("📄 File : GeneratedScripts/LoginTest.java");
            System.out.println("====================================");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}