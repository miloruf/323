package ch.bbw.m323;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Generiert 100 zufällige Buch-Testdatensätze.
 * Seed = 42 für eindeutige Reproduzierbarkeit.
 *
 * @author Manuela Ruf
 * @version 26.05.2026
 */
public class TestdatenGenerator {

    private static final String[] ARTIKEL = {
        "Das", "Die", "Der", "Ein", "Über", "Zwischen", "Im", "Am", "Jenseits", "Durch"
    };
    private static final String[] ADJEKTIVE = {
        "grosse", "letzte", "dunkle", "stille", "ferne", "kalte", "helle", "verborgene", "alte", "neue"
    };
    private static final String[] NOMEN = {
        "Meer", "Licht", "Traum", "Weg", "Nacht", "Sommer", "Winter", "Morgen",
        "Tal", "Wald", "Geheimnis", "Reise", "Stille", "Schatten", "Feuer"
    };

    private static final Autor[] AUTOREN = {
        new Autor("Bachmann, Ingeborg", "AT", 1926),
        new Autor("Berg, Sibylle",       "CH", 1962),
        new Autor("Dobelli, Rolf",       "CH", 1966),
        new Autor("Dürrenmatt, Friedrich","CH", 1921),
        new Autor("Frisch, Max",         "CH", 1911),
        new Autor("Kästner, Erich",      "DE", 1899),
        new Autor("Mann, Thomas",        "DE", 1875),
        new Autor("Muschg, Adolf",       "CH", 1934),
        new Autor("Spyri, Johanna",      "CH", 1827),
        new Autor("Stamm, Peter",        "CH", 1963)
    };

    public static List<Buch> generieren() {
        List<Buch> buecher = new ArrayList<>();
        Random rnd = new Random(42); // fester Seed -> immer gleiche Daten
        Genre[] genres = Genre.values();

        for (int i = 0; i < 100; i++) {
            String titel = ARTIKEL[rnd.nextInt(ARTIKEL.length)] + " "
                         + ADJEKTIVE[rnd.nextInt(ADJEKTIVE.length)] + " "
                         + NOMEN[rnd.nextInt(NOMEN.length)]
                         + " Nr." + (i + 1);

            Autor autor      = AUTOREN[rnd.nextInt(AUTOREN.length)];
            double preis     = Math.round((5.0 + rnd.nextDouble() * 45.0) * 100.0) / 100.0;
            int seiten       = 80 + rnd.nextInt(721);
            Genre genre      = genres[rnd.nextInt(genres.length)];
            int jahr         = 1950 + rnd.nextInt(75);
            int monat        = 1 + rnd.nextInt(12);
            int tag          = 1 + rnd.nextInt(28); // max 28, damit kein ungültiges Datum
            LocalDate datum  = LocalDate.of(jahr, monat, tag);
            float bewertung  = Math.round((1.0f + rnd.nextFloat() * 4.0f) * 10.0f) / 10.0f;
            boolean vergriffen = rnd.nextBoolean();

            buecher.add(new Buch(titel, autor, preis, seiten, genre, datum, bewertung, vergriffen));
        }

        return buecher;
    }
}
