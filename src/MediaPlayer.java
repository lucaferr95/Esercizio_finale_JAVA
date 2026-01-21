import Esercizio.Enumeration.Genere;
import Esercizio.Exception.ElementoNonTrovatoException;
import Esercizio.Exception.IllegalDurataException;
import Esercizio.Exception.IllegalYearException;
import Esercizio.Exception.NullTitleException;
import Esercizio.Interfaccia.Ricercabile;
import Esercizio.Models.AlbumMusicale;
import Esercizio.Models.Film;
import Esercizio.Models.Libro;
import Esercizio.Models.MediaItem;
import com.github.javafaker.Faker;

import java.util.*;
import java.util.stream.Collectors;

public class MediaPlayer {
    public static void main(String[] args) throws NullTitleException, IllegalYearException, IllegalDurataException {
        Faker faker = new Faker(Locale.ITALY); // locale italiano
        List<MediaItem> mediaItems = new ArrayList<>();

        // genero 3 libri
        for (int i = 0; i < 3; i++) {
            String genereString = faker.book().genre();
            Genere genereEnum;
            try {
                genereEnum = Genere.valueOf(genereString.toUpperCase());
            } catch (IllegalArgumentException e) {
                genereEnum = Genere.COMMEDIA;
            }

            Libro libro = new Libro(
                    faker.book().title(),
                    faker.number().numberBetween(1900, 2025),
                    faker.book().author(),
                    faker.number().numberBetween(100, 800),
                    genereEnum
            );
            mediaItems.add(libro);
        }

        // genero 3 film
        for (int i = 0; i < 3; i++) {
            String genereString = faker.book().genre();
            Genere genereEnum;
            try {
                genereEnum = Genere.valueOf(genereString.toUpperCase());
            } catch (IllegalArgumentException e) {
                genereEnum = Genere.COMMEDIA;
            }

            Film film = new Film(
                    faker.book().title(),
                    faker.number().numberBetween(1950, 2025),
                    faker.number().randomDouble(0, 60, 280),
                    faker.name().fullName(),
                    genereEnum
            );
            mediaItems.add(film);
        }

        // genero 3 album musicali
        for (int j = 0; j < 3; j++) {
            AlbumMusicale album = new AlbumMusicale(
                    faker.music().instrument() + " Album",
                    faker.number().numberBetween(1960, 2025),
                    faker.artist().name(),
                    faker.number().numberBetween(5, 20),
                    faker.music().genre()
            );
            mediaItems.add(album);
        }

        // stampa di tutti gli elementi
        System.out.println("*********** STAMPO TUTTI GLI ELEMENTI CREATI********");
        System.out.println("=== LIBRI ===");
        mediaItems.stream()
                .filter(item -> item instanceof Libro)
                .forEach(item -> System.out.println(((Libro) item).getInfoDettagliata()));

        System.out.println("\n=== FILM ===");
        mediaItems.stream()
                .filter(item -> item instanceof Film)
                .forEach(item -> System.out.println(((Film) item).getInfoDettagliata()));

        System.out.println("\n=== ALBUM MUSICALI ===");
        mediaItems.stream()
                .filter(item -> item instanceof AlbumMusicale)
                .forEach(item -> System.out.println(((AlbumMusicale) item).getInfoDettagliata()));

        System.out.println("*******************************");

        try {
            AlbumMusicale album1 = new AlbumMusicale("Bad", 1995, "Michael Jackson", 10, "Pop");
            mediaItems.add(album1);
        } catch (NullTitleException | IllegalYearException e) {
            System.out.println("!!! Errore album1: " + e.getMessage());
        }

        try {
            AlbumMusicale album2 = new AlbumMusicale("Thriller", 2027, "Michael Jackson", 20, "Pop");
            mediaItems.add(album2);
        } catch (NullTitleException | IllegalYearException e) {
            System.out.println("!!! Errore album2: " + e.getMessage());
        }

        try {
            Film film2 = new Film("Pinocchio", 1950, -1, "Collodi", Genere.FANTASY);
            mediaItems.add(film2);
        } catch (IllegalDurataException | IllegalYearException | NullTitleException e) {
            System.out.println("!!! Errore film2: " + e.getMessage());
        }



        System.out.println("***PROVO A CERCARE IL TITOLO DI UN ALBUM MUSICALE ***");
        try {
            AlbumMusicale album1 = new AlbumMusicale("Bad", 1995, "Michael Jackson", 10, "Pop");
            mediaItems.add(album1);
        } catch (NullTitleException | IllegalYearException e) {
            System.out.println("!!! Errore album1: " + e.getMessage());
        }

        try {
            AlbumMusicale album2 = new AlbumMusicale("Thriller", 2027, "Michael Jackson", 20, "Pop");
            mediaItems.add(album2);
        } catch (NullTitleException | IllegalYearException e) {
            System.out.println("!!! Errore album2: " + e.getMessage());
        }

        try {
            Film film2 = new Film("Pinocchio", 1950, -1, "Collodi", Genere.FANTASY);
            mediaItems.add(film2);
        } catch (IllegalDurataException | IllegalYearException | NullTitleException e) {
            System.out.println("!!! Errore film2: " + e.getMessage());
        }
try {
            Film film2 = new Film("Pinocchio", 1950, 100, "Collodi", Genere.FANTASY);
            mediaItems.add(film2);
        } catch (IllegalDurataException | IllegalYearException | NullTitleException e) {
            System.out.println("!!! Errore film2: " + e.getMessage());
        }

        System.out.println("***PROVO A CERCARE IL TITOLO DI UN ALBUM MUSICALE ***");
        try {
            List<MediaItem> risultatiTitolo = mediaItems.stream()
                    .filter(item -> ((Ricercabile) item).matches("Bam"))
                    .toList();

            if (risultatiTitolo.isEmpty()) {
                throw new ElementoNonTrovatoException("!!! Nessun elemento trovato con questo titolo !!!");
            }

            risultatiTitolo.forEach(item ->
                    System.out.println("Titolo corrispondente alla tua ricerca: " + item.getInfoDettagliata()));
        } catch (ElementoNonTrovatoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("***RICERCA PER AUTORE ***");
        try {
            List<MediaItem> risultatiAutore = mediaItems.stream()
                    .filter(item -> ((Ricercabile) item).matches("Collodi"))
                    .toList();

            if (risultatiAutore.isEmpty()) {
                throw new ElementoNonTrovatoException("!!! Nessun elemento trovato con questo autore !!!");
            }

            risultatiAutore.forEach(item ->
                    System.out.println("Autore corrispondente: " + item.getInfoDettagliata()));
        } catch (ElementoNonTrovatoException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("****************************");

        // ordinamento
        System.out.println("****ORDINO LA LISTA PER TITOLO");
        List<MediaItem> listaOrdinataPerTitolo = mediaItems.stream()
                .sorted(Comparator.comparing(MediaItem::getTitolo))
                .toList();
        listaOrdinataPerTitolo.forEach(item -> System.out.println(item.getInfoDettagliata()));

        System.out.println("***ORDINO PER ANNO ****");
        List<MediaItem> listaOrdinataPerAnno = mediaItems.stream()
                .sorted(Comparator.comparing(MediaItem::getAnno))
                .toList();
        listaOrdinataPerAnno.forEach(item -> System.out.println(item.getInfoDettagliata()));

        // raggruppamento per autore
        System.out.println("****RAGGRUPPO PER AUTORE ********");
        Map<String, List<MediaItem>> listaRaggruppataPerAutore = mediaItems.stream()
                .collect(Collectors.groupingBy(MediaItem::getAutore));

        listaRaggruppataPerAutore.forEach((autore, items) -> {
            System.out.println("Autore: " + autore);
            items.forEach(item -> System.out.println(" - " + item.getInfoDettagliata()));
        });

        // statistiche
        System.out.println("***MEDIA DEGLI ANNI DI PUBBLICAZIONE ***");
        double mediaAnniPubblicazione = mediaItems.stream()
                .collect(Collectors.averagingInt(MediaItem::getAnno));
        System.out.println("La media degli anni di pubblicazione è: " + mediaAnniPubblicazione);

        System.out.println("*** TOTALE ELEMENTI PER TIPO ******");
        int totaleLibri = (int) mediaItems.stream().filter(i -> i instanceof Libro).count();
        int totaleFilm = (int) mediaItems.stream().filter(i -> i instanceof Film).count();
        int totaleAlbum = (int) mediaItems.stream().filter(i -> i instanceof AlbumMusicale).count();

        System.out.println("Il catalogo è composto da: " + totaleLibri + " libri, "
                + totaleFilm + " film, e " + totaleAlbum + " album musicali.");

        System.out.println("*** PROVO A CERCARE IL NUMERO MASSIMO DI TRACCE DI UN ALBUM MUSICALE");
         int numTracceMaggiore= mediaItems.stream()
                                           .filter(i->i instanceof AlbumMusicale)
                                           .mapToInt(item -> ((AlbumMusicale) item).getNumeroTracce())
                                           .max()
                                           .orElse(0);

        System.out.println("Il numero maggiore di tracce in un album è di: " + numTracceMaggiore + " tracce" );

    }
}
