package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test; 
import org.junit.jupiter.api.BeforeEach;

class PartitaTest {
	
	private Partita partita;

    @BeforeEach
    public void setUp() {
        partita = new Partita();
    }

    @Test
    public void testVinta_Inizio() {
        assertFalse(partita.vinta());
    }

    @Test
    public void testIsFinita_CfuZero() {
        partita.getGiocatore().setCfu(0);
        assertTrue(partita.isFinita());
    }

    @Test
    public void testVinta_StanzaVincente() {
        partita.getLabirinto().setStanzaCorrente(partita.getLabirinto().getStanzaVincente());
        assertTrue(partita.vinta());
    }
}
