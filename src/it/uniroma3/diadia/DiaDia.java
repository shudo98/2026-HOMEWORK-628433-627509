package it.uniroma3.diadia;
import java.util.Scanner;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il letodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 *         (da un'idea di Michael Kolling and David J. Barnes) 
 *          
 * @version base
 */

public class DiaDia {
	static final private String MESSAGGIO_BENVENUTO = ""+
            "Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
            "Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
            "I locali sono popolati da strani personaggi, " +
            "alcuni amici, altri... chissa!\n"+
            "Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
            "puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
            "o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
            "Per conoscere le istruzioni usa il comando 'aiuto'.";
    
    static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

    private Partita partita;
    private IOConsole io;

    public DiaDia(IOConsole console) {
        this.io = console;
        this.partita = new Partita();
    }

    public void gioca() {
        String istruzione; 

        this.io.mostraMessaggio(MESSAGGIO_BENVENUTO);
        do {
            istruzione = this.io.leggiRiga();
        } while (!processaIstruzione(istruzione));
    }   

    private boolean processaIstruzione(String istruzione) {
        Comando comandoDaEseguire = new Comando(istruzione);

        if (comandoDaEseguire.getNome() == null) {
            this.io.mostraMessaggio("Comando vuoto");
            return false;
        }

        if (comandoDaEseguire.getNome().equals("fine")) {
            this.fine(); 
            return true;
        } else if (comandoDaEseguire.getNome().equals("vai")) {
            this.vai(comandoDaEseguire.getParametro());
        } else if (comandoDaEseguire.getNome().equals("aiuto")) {
            this.aiuto();
        } else if (comandoDaEseguire.getNome().equals("prendi")) {
            this.prendi(comandoDaEseguire.getParametro());
        } else if (comandoDaEseguire.getNome().equals("posa")) {
            this.posa(comandoDaEseguire.getParametro());
        } else {
            this.io.mostraMessaggio("Comando sconosciuto");
        }

        if (this.partita.vinta()) {
            this.io.mostraMessaggio("Hai vinto!");
            return true;
        } else {
            return false;
        }
    }   

    private void aiuto() {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i< elencoComandi.length; i++) 
            sb.append(elencoComandi[i]).append(" ");
        this.io.mostraMessaggio(sb.toString());
    }

    private void vai(String direzione) {
        if(direzione==null) {
            this.io.mostraMessaggio("Dove vuoi andare ?");
            return;
        }
        
        Stanza prossimaStanza = this.partita.getLabirinto().getStanzaCorrente().getStanzaAdiacente(direzione);
        if (prossimaStanza == null) {
            this.io.mostraMessaggio("Direzione inesistente");
        } else {
            this.partita.getLabirinto().setStanzaCorrente(prossimaStanza);
            int cfu = this.partita.getGiocatore().getCfu();
            this.partita.getGiocatore().setCfu(cfu - 1);
        }
        this.io.mostraMessaggio(this.partita.getLabirinto().getStanzaCorrente().getDescrizione());
        this.io.mostraMessaggio("CFU rimanenti: " + this.partita.getGiocatore().getCfu());
    }

    private void prendi(String nomeAttrezzo) {
        if (nomeAttrezzo == null) {
            this.io.mostraMessaggio("Cosa vuoi prendere?");
            return;
        }
        Stanza stanzaCorrente = this.partita.getLabirinto().getStanzaCorrente();
        Attrezzo a = stanzaCorrente.getAttrezzo(nomeAttrezzo);
        if (a != null) {
            if (this.partita.getGiocatore().getBorsa().addAttrezzo(a)) {
                stanzaCorrente.removeAttrezzo(a);
                this.io.mostraMessaggio("Hai preso " + nomeAttrezzo);
            } else {
                this.io.mostraMessaggio("Borsa piena o attrezzo troppo pesante!");
            }
        } else {
            this.io.mostraMessaggio("Attrezzo non presente nella stanza.");
        }
    }

    private void posa(String nomeAttrezzo) {
        if (nomeAttrezzo == null) {
            this.io.mostraMessaggio("Cosa vuoi posare?");
            return;
        }
        Attrezzo a = this.partita.getGiocatore().getBorsa().removeAttrezzo(nomeAttrezzo);
        if (a != null) {
            this.partita.getLabirinto().getStanzaCorrente().addAttrezzo(a);
            this.io.mostraMessaggio("Hai posato " + nomeAttrezzo);
        } else {
            this.io.mostraMessaggio("Attrezzo non presente nella borsa.");
        }
    }

    private void fine() {
        this.io.mostraMessaggio("Grazie di aver giocato!"); 
    }

    public static void main(String[] argc) {
        IOConsole console = new IOConsole();
        DiaDia gioco = new DiaDia(console);
        gioco.gioca();
    }
}
