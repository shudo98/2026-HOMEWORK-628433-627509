package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

/**
 * Questa classe modella una partita del gioco
 *
 * @author  docente di POO
 * @see Stanza
 * @version base
 */

public class Partita {
	private Labirinto labirinto;
    private Giocatore giocatore;
    private boolean finita;
    
    public Partita() {
        this.labirinto = new Labirinto();
        this.giocatore = new Giocatore();
        this.finita = false;
    }

    public Labirinto getLabirinto() {
        return this.labirinto;
    }

    public Giocatore getGiocatore() {
        return this.giocatore;
    }
    
    public boolean vinta() {
        return this.labirinto.getStanzaCorrente() == this.labirinto.getStanzaVincente();
    }

    public boolean isFinita() {
        return finita || vinta() || (this.giocatore.getCfu() == 0);
    }

    public void setFinita() {
        this.finita = true;
    }
}
