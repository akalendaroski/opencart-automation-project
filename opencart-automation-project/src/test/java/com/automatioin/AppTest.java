package com.automation.tests;

import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class AppTest {

    @Test
    public void sampleTest() {
        // Ова е пример тест
        System.out.println("Test is running!");
        assertTrue(true, "Пример assert: секогаш true");
    }
}