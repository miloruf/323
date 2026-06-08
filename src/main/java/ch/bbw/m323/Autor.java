package ch.bbw.m323;

import java.util.Comparator;

/**
 * Datenklasse Autor
 * Für Erweiterte Anforderung I: Buch hat eine Assoziation zu Autor.
 * Autor implementiert Comparable, damit Buch beim Vergleich die Methoden
 * von Autor nutzt – und nicht per Getter direkt auf Autor-Attribute zugreift.
 *
 * Natural Order von Autor: 1. nach Name, 2. nach Geburtsjahr
 *
 * @author Manuela Ruf
 * @version 26.05.2026
 */
public class Autor implements Comparable<Autor> {

    private String name;
    private String nationalitaet;
    private int geburtsjahr;

    // Comparator-Attribut in der Klasse: nach Nationalität, dann Name
    public static final Comparator<Autor> NACH_NATIONALITAET_DANN_NAME =
            Comparator.comparing(Autor::getNationalitaet)
                      .thenComparing(Autor::getName);

    public Autor(String name, String nationalitaet, int geburtsjahr) {
        this.name = name;
        this.nationalitaet = nationalitaet;
        this.geburtsjahr = geburtsjahr;
    }

    // Natural Order: 1. Name alphabetisch, 2. Geburtsjahr aufsteigend
    @Override
    public int compareTo(Autor other) {
        int c = this.name.compareTo(other.name);
        if (c != 0) return c;
        return Integer.compare(this.geburtsjahr, other.geburtsjahr);
    }

    public String getName() { return name; }
    public String getNationalitaet() { return nationalitaet; }
    public int getGeburtsjahr() { return geburtsjahr; }

    @Override
    public String toString() {
        return name + " (" + nationalitaet + ", *" + geburtsjahr + ")";
    }
}
