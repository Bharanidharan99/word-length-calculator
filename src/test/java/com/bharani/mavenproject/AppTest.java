package com.bharani.mavenproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {
    @Test
    public void testWordLength() {
        String testWord = "hello";
        assertEquals(5, testWord.length());
    }
}
