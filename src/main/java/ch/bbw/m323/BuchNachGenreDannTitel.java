package ch.bbw.m323;

import java.util.Comparator;

/**
 * Abgeleitete Comparator-Klasse für Buch
 * Sortiert: 1. nach Genre, 2. nach Titel, 3. nach Seitenanzahl
 *
 * @author Manuela Ruf
 * @version 26.05.2026
 */
public class BuchNachGenreDannTitel implements Comparator<Buch> {

    @Override
    public int compare(Buch b1, Buch b2) {
        // 1. nach Genre (alphabetisch nach Enum-Name)
        int c = b1.getGenre().compareTo(b2.getGenre());
        if (c != 0) return c;
        // 2. gleicher Genre: nach Titel
        c = b1.getTitel().compareTo(b2.getTitel());
        if (c != 0) return c;
        // 3. gleicher Titel: nach Seitenanzahl aufsteigend
        return Integer.compare(b1.getSeitenanzahl(), b2.getSeitenanzahl());
    }
}
