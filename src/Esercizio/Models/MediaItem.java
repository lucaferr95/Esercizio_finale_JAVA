package Esercizio.Models;

import Esercizio.Exception.IllegalYearException;
import Esercizio.Exception.NullTitleException;

import java.time.Year;

public abstract class MediaItem {
    private String titolo;
    private int anno;
    private String autore;

    public MediaItem(String titolo, int anno, String autore) throws NullTitleException, IllegalYearException {
        this.setTitolo(titolo);
        this.setAnno(anno);
        this.setAutore(autore);
    }
    public void setAutore(String autore) {
        if(autore==null || autore.isBlank()) {
            this.autore="Anonimo";
        } else {
            this.autore = autore.trim();
        }
    }

    public void setAnno(int anno) throws IllegalYearException {
        if (anno<0) {throw new IllegalYearException("La data non è valida");}
        this.anno= anno;
    }

    public void setTitolo(String titolo) throws NullTitleException {
        if (titolo==null || titolo.isBlank()) {throw  new NullTitleException("Titolo non valido");}
        this.titolo=titolo.trim();
    }

    public String getTitolo () {
            return titolo;
        }

        public int getAnno () {
            return anno;
        }

        public String getAutore () {
            return autore;
        }

    @Override
    public String toString() {
        return "MediaItem{" +
                "titolo='" + titolo + '\'' +
                ", anno=" + anno +
                ", autore='" + autore + '\'' +
                '}';
    }

    public abstract String getInfoDettagliata ();
    }
