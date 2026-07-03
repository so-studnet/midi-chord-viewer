package model;

public final class Chord {
    public enum Kind { NONE, SINGLE_NOTE, INTERVAL, CHORD, UNRESOLVED }

    public final Kind kind;
    public final String label;
    public final boolean approximate;

    private Chord(Kind kind, String label, boolean approximate) {
        this.kind = kind;
        this.label = label;
        this.approximate = approximate;
    }

    public static Chord none() {
        return new Chord(Kind.NONE, "-", false);
    }

    public static Chord singleNote(int midiNote) {
        return new Chord(Kind.SINGLE_NOTE, NoteNames.fullName(midiNote), false);
    }

    public static Chord interval(int lowNote, int highNote) {
        int semitones = highNote - lowNote;
        String label = NoteNames.fullName(lowNote) + " - " + NoteNames.fullName(highNote)
                + " (" + Intervals.name(semitones) + ")";
        return new Chord(Kind.INTERVAL, label, false);
    }

    public static Chord resolved(int rootPitchClass, ChordTemplate template, int bassNote) {
        return new Chord(Kind.CHORD, label(rootPitchClass, template, bassNote), false);
    }

    public static Chord approximate(int rootPitchClass, ChordTemplate template, int bassNote) {
        return new Chord(Kind.CHORD, label(rootPitchClass, template, bassNote) + "(?)", true);
    }

    public static Chord unresolved() {
        return new Chord(Kind.UNRESOLVED, "該当コードなし", false);
    }

    private static String label(int rootPitchClass, ChordTemplate template, int bassNote) {
        String label = NoteNames.pitchClassName(rootPitchClass) + template.suffix;
        int bassPitchClass = ((bassNote % 12) + 12) % 12;
        if (bassPitchClass != rootPitchClass) {
            label += "/" + NoteNames.pitchClassName(bassPitchClass);
        }
        return label;
    }
}
