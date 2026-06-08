package ch.bbw.m323;

import java.util.*;

/**
 * ERWEITERTE ANFORDERUNG II – Tiefer Einblick in Java-Interna
 *
 * Ich habe die OpenJDK-Quellen (openjdk/jdk auf GitHub) analysiert,
 * um zu verstehen, wie Java Comparable, Reverse Order und das Sortieren
 * intern umsetzt.
 *
 * @author Manuela Ruf
 * @version 26.05.2026
 */
public class TiefEinsicht {

    public static void main(String[] args) {
        erklaereNaturalOrder();
        erklaereReverseOrder();
        erklaerenSortierAlgorithmus();
        eigensVorgehen();
    }

    // ======================================================================
    // 1. NATURAL ORDER – Was, Wo, Wie
    // ======================================================================
    static void erklaereNaturalOrder() {
        System.out.println("=== Natural Order – Was, Wo, Wie ===");
        System.out.println();
        System.out.println("WAS:");
        System.out.println("  Natural Order ist die 'natürliche' Sortierreihenfolge einer Klasse.");
        System.out.println("  Eine Klasse definiert sie, indem sie java.lang.Comparable<T>");
        System.out.println("  implementiert und die Methode int compareTo(T o) überschreibt.");
        System.out.println("  Gibt compareTo() einen negativen Wert zurück, kommt 'this' vor 'o'.");
        System.out.println("  0 bedeutet gleich, positiv bedeutet 'this' kommt nach 'o'.");
        System.out.println();
        System.out.println("WO (OpenJDK-Quelle):");
        System.out.println("  Interface:  java.lang.Comparable  (java/lang/Comparable.java)");
        System.out.println("  Aufruf in:  java.util.TimSort     (java/util/TimSort.java)");
        System.out.println("  Konkret:    TimSort.countRunAndMakeAscending() und");
        System.out.println("              TimSort.binarySort() rufen den Comparator auf,");
        System.out.println("              der beim Aufruf von Collections.sort(list) intern");
        System.out.println("              als (Comparator<Object>) e1.compareTo(e2) umgesetzt wird.");
        System.out.println();
        System.out.println("WIE:");
        System.out.println("  Collections.sort(list)");
        System.out.println("    -> list.sort(null)");
        System.out.println("    -> Arrays.sort(a, 0, size)");
        System.out.println("    -> TimSort.sort(a, lo, hi, null, ...)");
        System.out.println("    -> beim Vergleich: ((Comparable<Object>) a[i]).compareTo(a[j])");
        System.out.println();

        // kleines Codebeispiel
        List<Buch> liste = TestdatenGenerator.generieren();
        Collections.sort(liste); // Natural Order via Buch.compareTo()
        System.out.println("  Beispiel: Collections.sort() mit Natural Order (erste 3 Bücher):");
        liste.stream().limit(3).forEach(b -> System.out.println("    " + b.getTitel()));
        System.out.println();
    }

    // ======================================================================
    // 2. REVERSE ORDER – Was, Wo, Wie
    // ======================================================================
    static void erklaereReverseOrder() {
        System.out.println("=== Reverse Order – Was, Wo, Wie ===");
        System.out.println();
        System.out.println("WAS:");
        System.out.println("  Reverse Order kehrt die Natural Order um.");
        System.out.println("  Statt a.compareTo(b) wird b.compareTo(a) aufgerufen.");
        System.out.println("  Damit wird die Sortierreihenfolge einfach umgekehrt.");
        System.out.println();
        System.out.println("WO (OpenJDK-Quelle):");
        System.out.println("  Methode:    Collections.reverseOrder()");
        System.out.println("              (java/util/Collections.java)");
        System.out.println("  Gibt zurück: ein privates inneres Objekt 'ReverseComparator'");
        System.out.println("               (innere Klasse in Collections.java, implementiert");
        System.out.println("               Comparator<Object> und Serializable)");
        System.out.println();
        System.out.println("WIE (vereinfachter Blick in den Quellcode):");
        System.out.println("  private static class ReverseComparator implements Comparator<Object> {");
        System.out.println("      public int compare(Object o1, Object o2) {");
        System.out.println("          return ((Comparable<Object>) o2).compareTo(o1); // o2 statt o1!");
        System.out.println("      }");
        System.out.println("  }");
        System.out.println();
        System.out.println("  Alternativ: list.sort(Comparator.reversed())");
        System.out.println("  Das gibt ein neues Comparator-Objekt zurück, das intern");
        System.out.println("  compare(o2, o1) statt compare(o1, o2) aufruft.");
        System.out.println();

        List<Buch> liste = TestdatenGenerator.generieren();
        liste.sort(Collections.reverseOrder());
        System.out.println("  Beispiel: Reverse Order (erste 3 Bücher absteigend nach Titel):");
        liste.stream().limit(3).forEach(b -> System.out.println("    " + b.getTitel()));
        System.out.println();
    }

    // ======================================================================
    // 3. SORTIERALGORITHMUS – Was, Wo, Wie, Algorithmus
    // ======================================================================
    static void erklaerenSortierAlgorithmus() {
        System.out.println("=== Sortieralgorithmus von Java – Was, Wo, Wie ===");
        System.out.println();
        System.out.println("WAS:");
        System.out.println("  Java verwendet für das Sortieren von Objekten den TimSort-Algorithmus.");
        System.out.println("  TimSort ist ein hybrider Algorithmus aus Merge Sort und Insertion Sort.");
        System.out.println("  Er wurde 2002 von Tim Peters für Python entwickelt und 2009 in Java");
        System.out.println("  (ab Java 7) eingeführt.");
        System.out.println();
        System.out.println("WO (OpenJDK-Quelle):");
        System.out.println("  Klasse: java.util.TimSort  (java/util/TimSort.java)");
        System.out.println("  Aufruf: java.util.Arrays.sort(Object[]) -> TimSort.sort(...)");
        System.out.println("  Für primitive Typen (int[], double[]): java.util.DualPivotQuicksort");
        System.out.println("  (nicht stabil, aber schneller bei primitiven Typen)");
        System.out.println();
        System.out.println("WIE:");
        System.out.println("  TimSort arbeitet so:");
        System.out.println("  1. Das Array wird in 'Runs' aufgeteilt (bereits sortierte Teilfolgen).");
        System.out.println("  2. Für kleine Teilbereiche (< ~32 Elemente) wird");
        System.out.println("     binäre Insertion Sort verwendet.");
        System.out.println("  3. Die erkannten Runs werden dann mit Merge Sort zusammengeführt.");
        System.out.println("  4. TimSort nutzt eine Stack-Struktur, um Runs zu verwalten,");
        System.out.println("     und entscheidet anhand von Regeln, wann gemergt wird.");
        System.out.println();
        System.out.println("ALGORITHMUS:");
        System.out.println("  Zeitkomplexität: O(n log n) im schlechtesten Fall");
        System.out.println("                   O(n) bei bereits fast sortierten Daten");
        System.out.println("  Speicherkomplexität: O(n) (Hilfsarray für Merge)");
        System.out.println("  Stabil: JA – gleiche Elemente behalten ihre ursprüngliche Reihenfolge");
        System.out.println("  (Dual-Pivot Quicksort für Primitive: O(n log n), aber NICHT stabil)");
        System.out.println();
    }

    // ======================================================================
    // 4. EIGENES VORGEHEN
    // ======================================================================
    static void eigensVorgehen() {
        System.out.println("=== Eigenes Vorgehen ===");
        System.out.println();
        System.out.println("Ich habe die Quellen von OpenJDK auf GitHub (openjdk/jdk) analysiert.");
        System.out.println("Dabei bin ich so vorgegangen:");
        System.out.println("  1. Collections.sort(list) aufgerufen und geschaut, was intern passiert.");
        System.out.println("     -> Delegiert an list.sort(null), dann an Arrays.sort()");
        System.out.println("  2. In Arrays.java nach sort() gesucht und die Delegation zu");
        System.out.println("     TimSort.sort() gefunden.");
        System.out.println("  3. TimSort.java durchgelesen, besonders countRunAndMakeAscending()");
        System.out.println("     und binarySort() – dort passiert der eigentliche Vergleich.");
        System.out.println("  4. Für Reverse Order: Collections.reverseOrder() untersucht und");
        System.out.println("     die innere private Klasse ReverseComparator entdeckt.");
        System.out.println("  5. Comparator.reversed() in Comparator.java angeschaut –");
        System.out.println("     gibt einen neuen Comparator zurück, der compare(o2, o1) aufruft.");
        System.out.println();
    }
}
