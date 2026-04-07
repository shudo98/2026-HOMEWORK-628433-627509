package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LabirintoTest {

	private Labirinto labirinto;

    @BeforeEach
    public void setUp() {
        labirinto = new Labirinto();
    }

    @Test
    public void testStanzaCorrenteIniziale() {
        assertEquals("Atrio", labirinto.getStanzaCorrente().getNome());
    }

    @Test
    public void testStanzaVincente() {
        assertEquals("Biblioteca", labirinto.getStanzaVincente().getNome());
    }

    @Test
    public void testSetStanzaCorrente() {
        Stanza nuovaStanza = new Stanza("Nuova");
        labirinto.setStanzaCorrente(nuovaStanza);
        assertEquals(nuovaStanza, labirinto.getStanzaCorrente());
    }
}
