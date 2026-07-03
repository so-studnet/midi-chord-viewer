package model;

public final class NoteNames {
    private static final String[] NAMES = {
            "C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"
    };

    public static String pitchClassName(int pitchClass) {
        return NAMES[((pitchClass % 12) + 12) % 12];
    }

    public static String fullName(int midiNote) {
        int pitchClass = midiNote % 12;
        int octave = midiNote / 12 - 1;
        return pitchClassName(pitchClass) + octave;
    }

    private NoteNames() {
    }
}
