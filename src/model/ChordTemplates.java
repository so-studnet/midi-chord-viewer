package model;

import java.util.List;

public final class ChordTemplates {
    public static final List<ChordTemplate> ALL = List.of(
            new ChordTemplate("", 0, 4, 7),
            new ChordTemplate("m", 0, 3, 7),
            new ChordTemplate("dim", 0, 3, 6),
            new ChordTemplate("aug", 0, 4, 8),
            new ChordTemplate("sus2", 0, 2, 7),
            new ChordTemplate("sus4", 0, 5, 7),
            new ChordTemplate("6", 0, 4, 7, 9),
            new ChordTemplate("m6", 0, 3, 7, 9),
            new ChordTemplate("7", 0, 4, 7, 10),
            new ChordTemplate("7sus4", 0, 5, 7, 10),
            new ChordTemplate("maj7", 0, 4, 7, 11),
            new ChordTemplate("m7", 0, 3, 7, 10),
            new ChordTemplate("m7-5", 0, 3, 6, 10),
            new ChordTemplate("dim7", 0, 3, 6, 9),
            new ChordTemplate("m(maj7)", 0, 3, 7, 11),
            new ChordTemplate("aug7", 0, 4, 8, 10),
            new ChordTemplate("add9", 0, 2, 4, 7),
            new ChordTemplate("madd9", 0, 2, 3, 7),
            new ChordTemplate("9", 0, 2, 4, 7, 10),
            new ChordTemplate("maj9", 0, 2, 4, 7, 11),
            new ChordTemplate("m9", 0, 2, 3, 7, 10),
            new ChordTemplate("7(b9)", 0, 1, 4, 7, 10),
            new ChordTemplate("7(#9)", 0, 3, 4, 7, 10),
            new ChordTemplate("7(b5)", 0, 4, 6, 10),
            new ChordTemplate("7(#11)", 0, 4, 6, 7, 10),
            new ChordTemplate("11", 0, 2, 5, 7, 10),
            new ChordTemplate("m11", 0, 2, 3, 5, 7, 10),
            new ChordTemplate("13", 0, 2, 4, 7, 9, 10),
            new ChordTemplate("m13", 0, 2, 3, 7, 9, 10),
            new ChordTemplate("maj13", 0, 2, 4, 7, 9, 11)
    );

    private ChordTemplates() {
    }
}
