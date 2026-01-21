package Esercizio.Models;

import Esercizio.Enumeration.Genere;
import Esercizio.Exception.ElementoNonTrovatoException;
import Esercizio.Exception.IllegalDurataException;
import Esercizio.Exception.IllegalYearException;
import Esercizio.Exception.NullTitleException;
import Esercizio.Interfaccia.Ricercabile;

public class Film extends MediaItem implements Ricercabile {
    private double durata;
    private String regista;
    private Genere genere;

    public Film(String titolo, int anno, double durata, String regista, Genere genere) throws IllegalYearException, NullTitleException, IllegalDurataException {
        super(titolo, anno, regista);
        this.setRegista(regista);

        this.setDurata(durata);
        this.genere = genere;
    }

    public void setRegista(String regista) {
        if(regista==null || regista.isBlank()) {
            this.regista="Anonimo";
        } else {
            this.regista = regista.trim();
        }
    }

    public void setDurata(double durata) throws IllegalDurataException {
        if (durata < 0) {
            throw new IllegalDurataException("La durata non può essere minore di 0");
        }
        this.durata=durata;
    }

    public double getDurata() {
        return durata;
    }

    public String getRegista() {
        return regista;
    }

    public Genere getGenere() {
        return genere;
    }



    @Override
    public String getInfoDettagliata() {
        return "Film: " + getTitolo() + " (" + getAnno() + "), Regista: " + regista +
                ", Durata: " + durata + " min, Classificazione: " + genere;
    }

    @Override
    public boolean matches(String query) {
        String q= query.toLowerCase();
        return getTitolo().toLowerCase().contains(q)
                ||getRegista().toLowerCase().contains(q)
                ||getGenere().toString().toLowerCase().contains(q);
    }
}
