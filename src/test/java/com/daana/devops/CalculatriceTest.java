package com.daana.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatriceTest {

    @Test
    public void testerAddition() {
        Calculatrice calculatrice = new Calculatrice();

        int resultat = calculatrice.additionner(5, 3);

        assertEquals(8, resultat);
    }
}