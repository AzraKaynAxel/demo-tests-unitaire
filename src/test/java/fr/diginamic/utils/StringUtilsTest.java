package fr.diginamic.utils;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringUtilsTest {

    @BeforeAll
    public static void setUpBeforAllTests() {
        System.out.println("Befor all");
    }

    @BeforeEach
    public void setUpBeforeEachTests() {
        System.out.println("Before");
    }

    @Test
    public void testlevenshteinDistance() {

        int resultat = StringUtils.levenshteinDistance("Hello", null);

        assertEquals(-1, resultat);
    }

    @AfterEach
    public void tearDownAfterEachTests() {
        System.out.println("After");
    }

    @AfterAll
    public static void tearDownAfterAllTests() {
        System.out.println("After all");
    }
}
