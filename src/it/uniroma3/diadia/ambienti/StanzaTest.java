package it.uniroma3.diadia.ambienti;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaTest {
	private Stanza stanzaVuota;
    private Stanza stanzaPiena;
    private Attrezzo attrezzo;

    @BeforeEach
    public void setUp() {
        stanzaVuota = new Stanza("Vuota");
        stanzaPiena = new Stanza("Piena");
        attrezzo = new Attrezzo("spada", 5);
        stanzaPiena.addAttrezzo(attrezzo);
    }

    @Test
    public void testAddAttrezzo() {
        assertTrue(stanzaVuota.addAttrezzo(new Attrezzo("scudo", 3)));
    }

    @Test
    public void testGetAttrezzo() {
        assertEquals(attrezzo, stanzaPiena.getAttrezzo("spada"));
        assertNull(stanzaVuota.getAttrezzo("spada"));
    }

    @Test
    public void testRemoveAttrezzo() {
        assertTrue(stanzaPiena.removeAttrezzo(attrezzo));
        assertFalse(stanzaPiena.hasAttrezzo("spada"));
        assertFalse(stanzaVuota.removeAttrezzo(attrezzo));
    }

}
