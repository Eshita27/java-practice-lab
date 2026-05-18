package com.practice.java.basics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloJavaTest {

    @Test
    public void testGetWelcomeMessage() {

        HelloJava helloJava = new HelloJava();

        String expected = "Java Practice Repo is LIVE 🚀";
        String actual = helloJava.getWelcomeMessage();

        assertEquals(expected, actual);
    }
}