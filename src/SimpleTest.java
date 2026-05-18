package com.test;

import org.testng.annotations.Test;
import org.testng.Reporter;

public class SimpleTest {

    @Test
    public void testLogin() {
        System.out.println("Test Login running...");
        Reporter.log("Login test executed successfully");
    }

    @Test
    public void testSearch() {
        System.out.println("Test Search running...");
        Reporter.log("Search test executed successfully");
    }
}