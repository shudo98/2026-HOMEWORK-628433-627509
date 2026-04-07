package it.uniroma3.diadia.giocatore;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class BorsaTest {
	private Borsa borsa;
    private Attrezzo attrezzoLeggero;
    private Attrezzo attrezzoPesante;

    @BeforeEach
    public void setUp() {
        borsa = new Borsa(10);
        attrezzoLeggero = new Attrezzo("piuma", 1);
        attrezzoPesante = new Attrezzo("incudine", 11);
    }

    @Test
    public void testAddAttrezzo_PesoConsentito() {
        assertTrue(borsa.addAttrezzo(attrezzoLeggero));
    }

    @Test
    public void testAddAttrezzo_TroppoPesante() {
        assertFalse(borsa.addAttrezzo(attrezzoPesante));
    }

    @Test
    public void testRemoveAttrezzo() {
        borsa.addAttrezzo(attrezzoLeggero);
        assertEquals(attrezzoLeggero, borsa.removeAttrezzo("piuma"));
        assertTrue(borsa.isEmpty());
    }

}
