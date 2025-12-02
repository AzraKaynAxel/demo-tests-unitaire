package fr.diginamic.enumerations;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SaisonTest {

    @BeforeAll
    public static void setUpBeforAllTests() {
        System.out.println("Befor all");
    }

    @BeforeEach
    public void setUpBeforeEachTests() {
        System.out.println("Before");
    }

    @Test
    public void testValueOfLibelle() {
        Saison resultat = Saison.valueOfLibelle("Hiver");
        assertEquals(Saison.HIVER, resultat);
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
