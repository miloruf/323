package ch.bbw.m323;

import java.util.*;

/**
 * BuchSortieren – demonstriert alle Aspekte des funktionalen Sortierens
 *
 * Verwendete Attribute (jedes mind. 1x für Sortierung):
 *   titel, autor, preis, seitenanzahl, genre, erscheinungsDatum, bewertung, vergriffen
 *
 * @author Manuela Ruf
 * @version 26.05.2026
 */
public class BuchSortieren {

    public static void main(String[] args) {
        List<Buch> buecher = TestdatenGenerator.generieren();
        System.out.println("Bücher generiert: " + buecher.size());
        System.out.println();

        sortierenNaturalOrder(buecher);
        sortierenReverseOrder(buecher);
        sortierenAbgeleiteteKlasse(buecher);
        sortierenAnonymeKlasse(buecher);
        sortierenLambda(buecher);
        sortierenComparatorChain(buecher);
        sortierenComparatorAttribut(buecher);
        sortierenMitAssoziation(buecher);
    }

    // ======================================================================
    // 1. NATURAL ORDER (Comparable, mehrstufig)
    //    Buch.compareTo(): 1. Titel, 2. Erscheinungsdatum, 3. Preis
    // ======================================================================
    static void sortierenNaturalOrder(List<Buch> buecher) {
        System.out.println("=== 1. Natural Order (Comparable) ===");
        System.out.println("    Reihenfolge: Titel -> ErscheinungsDatum -> Preis");
        List<Buch> liste = new ArrayList<>(buecher);
        Collections.sort(liste); // ruft Buch.compareTo() auf
        druckeTop10(liste);
    }

    // ======================================================================
    // 2. REVERSE ORDER
    //    Umgekehrte Natural Order via Collections.reverseOrder()
    // ======================================================================
    static void sortierenReverseOrder(List<Buch> buecher) {
        System.out.println("=== 2. Reverse Order ===");
        System.out.println("    Umgekehrte Natural Order (Titel absteigend)");
        List<Buch> liste = new ArrayList<>(buecher);
        liste.sort(Collections.reverseOrder());
        druckeTop10(liste);
    }

    // ======================================================================
    // 3. ABGELEITETE COMPARATOR-KLASSE (mehrstufig)
    //    BuchNachGenreDannTitel: Genre -> Titel -> Seitenanzahl
    // ======================================================================
    static void sortierenAbgeleiteteKlasse(List<Buch> buecher) {
        System.out.println("=== 3. Abgeleitete Comparator-Klasse ===");
        System.out.println("    Reihenfolge: Genre -> Titel -> Seitenanzahl");
        List<Buch> liste = new ArrayList<>(buecher);
        liste.sort(new BuchNachGenreDannTitel());
        druckeTop10(liste);
    }

    // ======================================================================
    // 4. ANONYME KLASSE (mehrstufig)
    //    Erscheinungsjahr -> Bewertung absteigend -> Seitenanzahl
    // ======================================================================
    static void sortierenAnonymeKlasse(List<Buch> buecher) {
        System.out.println("=== 4. Anonyme Klasse ===");
        System.out.println("    Reihenfolge: Erscheinungsjahr -> Bewertung desc -> Seitenanzahl");
        List<Buch> liste = new ArrayList<>(buecher);
        liste.sort(new Comparator<Buch>() {
            @Override
            public int compare(Buch b1, Buch b2) {
                // 1. Erscheinungsjahr aufsteigend (verwendet: erscheinungsDatum)
                int c = Integer.compare(
                        b1.getErscheinungsDatum().getYear(),
                        b2.getErscheinungsDatum().getYear());
                if (c != 0) return c;
                // 2. Bewertung absteigend (verwendet: bewertung)
                c = Float.compare(b2.getBewertung(), b1.getBewertung());
                if (c != 0) return c;
                // 3. Seitenanzahl aufsteigend (verwendet: seitenanzahl)
                return Integer.compare(b1.getSeitenanzahl(), b2.getSeitenanzahl());
            }
        });
        druckeTop10(liste);
    }

    // ======================================================================
    // 5. LAMBDA EXPRESSION (mehrstufig)
    //    Preis aufsteigend -> Seitenanzahl -> Titel
    // ======================================================================
    static void sortierenLambda(List<Buch> buecher) {
        System.out.println("=== 5. Lambda Expression ===");
        System.out.println("    Reihenfolge: Preis -> Seitenanzahl -> Titel");
        List<Buch> liste = new ArrayList<>(buecher);
        liste.sort((b1, b2) -> {
            // 1. Preis aufsteigend (verwendet: preis)
            int c = Double.compare(b1.getPreis(), b2.getPreis());
            if (c != 0) return c;
            // 2. Seitenanzahl aufsteigend (verwendet: seitenanzahl)
            c = Integer.compare(b1.getSeitenanzahl(), b2.getSeitenanzahl());
            if (c != 0) return c;
            // 3. Titel alphabetisch (verwendet: titel)
            return b1.getTitel().compareTo(b2.getTitel());
        });
        druckeTop10(liste);
    }

    // ======================================================================
    // 6. COMPARATOR CHAIN (mehrstufig)
    //    vergriffen (verfügbar zuerst) -> Bewertung desc -> Preis
    // ======================================================================
    static void sortierenComparatorChain(List<Buch> buecher) {
        System.out.println("=== 6. Comparator Chain ===");
        System.out.println("    Reihenfolge: verfügbar zuerst -> Bewertung desc -> Preis");
        List<Buch> liste = new ArrayList<>(buecher);

        // false < true => vergriffen=false (verfügbar) kommt zuerst
        Comparator<Buch> chain = Comparator
                .comparing(Buch::isVergriffen)
                .thenComparing((b1, b2) -> Float.compare(b2.getBewertung(), b1.getBewertung()))
                .thenComparingDouble(Buch::getPreis);
        liste.sort(chain);
        druckeTop10(liste);
    }

    // ======================================================================
    // 7. COMPARATOR-ATTRIBUT IN DER DATENKLASSE
    //    Buch.NACH_PREIS_DANN_TITEL und Buch.NACH_BEWERTUNG_DESC
    // ======================================================================
    static void sortierenComparatorAttribut(List<Buch> buecher) {
        System.out.println("=== 7. Comparator-Attribut in der Datenklasse ===");

        System.out.println("    Buch.NACH_PREIS_DANN_TITEL:");
        List<Buch> preisListe = new ArrayList<>(buecher);
        preisListe.sort(Buch.NACH_PREIS_DANN_TITEL);
        druckeTop10(preisListe);

        System.out.println("    Buch.NACH_BEWERTUNG_DESC:");
        List<Buch> bewertungListe = new ArrayList<>(buecher);
        bewertungListe.sort(Buch.NACH_BEWERTUNG_DESC);
        druckeTop10(bewertungListe);
    }

    // ======================================================================
    // 8. ERWEITERTE ANFORDERUNG I – Sortierung über Assoziation Buch -> Autor
    //
    //    Wichtig: Buch greift NICHT per Getter auf Autor-Attribute zu,
    //    sondern verwendet die Vergleichsmethoden von Autor:
    //      - autor.compareTo(other.autor)           (Natural Order von Autor)
    //      - Autor.NACH_NATIONALITAET_DANN_NAME.compare(...)
    // ======================================================================
    static void sortierenMitAssoziation(List<Buch> buecher) {
        System.out.println("=== 8. Erweiterte Anforderung I – Sortierung über Autor-Assoziation ===");

        // Variante A: Natural Order von Autor (Name, Geburtsjahr), dann Buchtitel
        System.out.println("    A) Via Autor.compareTo() – Autor Natural Order, dann Titel:");
        List<Buch> autorListe = new ArrayList<>(buecher);
        autorListe.sort((b1, b2) -> {
            // Autor.compareTo() verwenden – KEIN direkter Getter-Zugriff auf Autor-Felder
            int c = b1.getAutor().compareTo(b2.getAutor());
            if (c != 0) return c;
            return b1.getTitel().compareTo(b2.getTitel());
        });
        druckeTop10(autorListe);

        // Variante B: Autor.NACH_NATIONALITAET_DANN_NAME, dann Erscheinungsdatum, dann Preis
        System.out.println("    B) Via Autor.NACH_NATIONALITAET_DANN_NAME, dann Datum, dann Preis:");
        List<Buch> nationalListe = new ArrayList<>(buecher);
        nationalListe.sort((b1, b2) -> {
            // Comparator von Autor direkt verwenden
            int c = Autor.NACH_NATIONALITAET_DANN_NAME.compare(b1.getAutor(), b2.getAutor());
            if (c != 0) return c;
            c = b1.getErscheinungsDatum().compareTo(b2.getErscheinungsDatum());
            if (c != 0) return c;
            return Double.compare(b1.getPreis(), b2.getPreis());
        });
        druckeTop10(nationalListe);
    }

    // Gibt die ersten 10 Einträge der Liste aus
    private static void druckeTop10(List<Buch> liste) {
        for (int i = 0; i < Math.min(10, liste.size()); i++) {
            System.out.println("  " + liste.get(i));
        }
        System.out.println("  ... (" + liste.size() + " Einträge total)");
        System.out.println();
    }
}
