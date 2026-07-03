package model;

public final class ChordTemplate {
    public final String suffix;
    public final int mask;

    public ChordTemplate(String suffix, int... intervals) {
        this.suffix = suffix;
        int m = 0;
        for (int interval : intervals) {
            m |= 1 << (interval % 12);
        }
        this.mask = m;
    }

    public int noteCount() {
        return Integer.bitCount(mask);
    }
}
