package Esercizio.Models;

import Esercizio.Enumeration.Genere;
import Esercizio.Exception.IllegalYearException;
import Esercizio.Exception.NullTitleException;
import Esercizio.Interfaccia.Ricercabile;

public class Libro extends MediaItem implements Ricercabile {
    private int numeroDiPagine;
    private Genere genere;

    public Libro(String titolo, int anno, String autore, int numeroDiPagine, Genere genere) throws IllegalYearException, NullTitleException {
        super(titolo, anno, autore);
        this.setNumeroDiPagine(numeroDiPagine);
        this.genere = genere;
    }

    public int getNumeroDiPagine() {
        return numeroDiPagine;
    }

    public void setNumeroDiPagine(int numeroDiPagine) {
        if (numeroDiPagine<0) { throw new IllegalArgumentException("Il numero di pagine non può essere minore di 0"); }
        this.numeroDiPagine = numeroDiPagine;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    @Override
    public String getInfoDettagliata() {
        return "Libro: " + getTitolo() + " (" + getAnno() + "), Autore: " + getAutore() +
                ", Pagine: " + numeroDiPagine + ", Genere: " + genere;
    }


    @Override
    public boolean matches(String query) {
        String q= query.toLowerCase();
        return getTitolo().toLowerCase().contains(q)
                ||getAutore().toLowerCase().contains(q)
                ||getGenere().toString().toLowerCase().contains(q);
    }
}

