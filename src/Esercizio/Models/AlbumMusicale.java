package Esercizio.Models;

import Esercizio.Exception.ElementoNonTrovatoException;
import Esercizio.Exception.IllegalYearException;
import Esercizio.Exception.NullTitleException;
import Esercizio.Interfaccia.Ricercabile;

public class AlbumMusicale extends MediaItem implements Ricercabile {
    private int numeroTracce;
    private String etichetta;

    public AlbumMusicale(String titolo, int anno, String autore, int numeroTracce, String etichetta) throws IllegalYearException, NullTitleException {
        super(titolo, anno, autore);
        this.setNumeroTracce(numeroTracce);
        this.setEtichetta(etichetta);
    }

    public void setEtichetta(String etichetta) {
            if (etichetta == null || etichetta.isBlank()) {
                this.etichetta = "sconosciuta";
            } else {
                this.etichetta = etichetta.trim();
            }
        }

        public void setNumeroTracce(int numeroTracce) {
        if (numeroTracce<0) throw new IllegalArgumentException("Il numero di tracce non può essere inferiore a 0");
        this.numeroTracce= numeroTracce;
    }

    public int getNumeroTracce() {
        return numeroTracce;
    }

    public String getEtichetta() {
        return etichetta;
    }

    @Override
    public String getInfoDettagliata() {
        return "Album : " + getTitolo() + " (" + getAnno() + "), Autore: " + getAutore() +
                ", Numero tracce: " + numeroTracce +
                ", Etichetta: " + etichetta;
    }

    @Override
    public boolean matches(String query) {
        String q= query.toLowerCase();
        return getTitolo().toLowerCase().contains(q)
                ||getAutore().toLowerCase().contains(q)
                ||getEtichetta().toLowerCase().contains(q);
    }

}
