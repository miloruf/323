package ch.bbw.m323;

import java.time.LocalDate;
import java.util.Comparator;

/**
 * Datenklasse Buch – implementiert Comparable für die Natural Order
 *
 * Attribute und Datentypen:
 *   titel           String
 *   autor           Autor         (eigene Klasse – kein primitiver Typ / Wrapper / String) ✓
 *   preis           double        (primitiver Typ)
 *   seitenanzahl    int           (primitiver Typ)
 *   genre           Genre         (Enum – kein primitiver Typ / Wrapper / String) ✓
 *   erscheinungsDatum LocalDate   (kein primitiver Typ / Wrapper / String) ✓
 *   bewertung       float         (primitiver Typ)
 *   vergriffen      boolean       (primitiver Typ)
 *
 * Natural Order (mehrstufig): 1. Titel, 2. Erscheinungsdatum, 3. Preis
 *
 * @author Manuela Ruf
 * @version 26.05.2026
 */
public class Buch implements Comparable<Buch> {

    private String titel;
    private Autor autor;
    private double preis;
    private int seitenanzahl;
    private Genre genre;
    private LocalDate erscheinungsDatum;
    private float bewertung;
    private boolean vergriffen;

    // --- Comparator-Attribute in der Datenklasse ---

    // Sortierung nach Preis aufsteigend, bei gleichem Preis nach Titel
    public static final Comparator<Buch> NACH_PREIS_DANN_TITEL =
            Comparator.comparingDouble(Buch::getPreis)
                      .thenComparing(Buch::getTitel);

    // Sortierung nach Bewertung absteigend, dann nach Titel
    public static final Comparator<Buch> NACH_BEWERTUNG_DESC =
            Comparator.comparingDouble((Buch b) -> b.getBewertung())
                      .reversed()
                      .thenComparing(Buch::getTitel);

    public Buch(String titel, Autor autor, double preis, int seitenanzahl,
                Genre genre, LocalDate erscheinungsDatum, float bewertung, boolean vergriffen) {
        this.titel = titel;
        this.autor = autor;
        this.preis = preis;
        this.seitenanzahl = seitenanzahl;
        this.genre = genre;
        this.erscheinungsDatum = erscheinungsDatum;
        this.bewertung = bewertung;
        this.vergriffen = vergriffen;
    }

    // --- Natural Order (Comparable) – mehrstufig ---
    // Stufe 1: nach Titel alphabetisch
    // Stufe 2: bei gleichem Titel nach Erscheinungsdatum
    // Stufe 3: bei gleichem Datum nach Preis aufsteigend
    @Override
    public int compareTo(Buch other) {
        int c = this.titel.compareTo(other.titel);
        if (c != 0) return c;
        c = this.erscheinungsDatum.compareTo(other.erscheinungsDatum);
        if (c != 0) return c;
        return Double.compare(this.preis, other.preis);
    }

    // --- Getter ---
    public String getTitel() { return titel; }
    public Autor getAutor() { return autor; }
    public double getPreis() { return preis; }
    public int getSeitenanzahl() { return seitenanzahl; }
    public Genre getGenre() { return genre; }
    public LocalDate getErscheinungsDatum() { return erscheinungsDatum; }
    public float getBewertung() { return bewertung; }
    public boolean isVergriffen() { return vergriffen; }

    @Override
    public String toString() {
        return String.format("%-40s | %-24s | %5.2f CHF | %4d S | %-15s | %s | %.1f Sterne | %s",
                titel,
                autor.getName(),
                preis,
                seitenanzahl,
                genre,
                erscheinungsDatum,
                bewertung,
                vergriffen ? "vergriffen" : "verfügbar");
    }
}
