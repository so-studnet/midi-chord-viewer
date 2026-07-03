package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class ChordAnalyzer {

    private static final int APPROXIMATE_MATCH_THRESHOLD = 3;

    public Chord analyze(Set<Integer> pressedNotes) {
        if (pressedNotes.isEmpty()) {
            return Chord.none();
        }
        if (pressedNotes.size() == 1) {
            return Chord.singleNote(pressedNotes.iterator().next());
        }

        int bassNote = pressedNotes.stream().min(Integer::compareTo).orElseThrow();

        if (pressedNotes.size() == 2) {
            List<Integer> sorted = new ArrayList<>(pressedNotes);
            sorted.sort(Integer::compareTo);
            return Chord.interval(sorted.get(0), sorted.get(1));
        }

        int mask = 0;
        for (int note : pressedNotes) {
            mask |= 1 << (note % 12);
        }

        Match exact = findBestExactMatch(mask, bassNote);
        if (exact != null) {
            return Chord.resolved(exact.rootPitchClass, exact.template, bassNote);
        }

        Match approximate = findBestApproximateMatch(mask);
        if (approximate != null && approximate.matched >= APPROXIMATE_MATCH_THRESHOLD) {
            return Chord.approximate(approximate.rootPitchClass, approximate.template, bassNote);
        }

        return Chord.unresolved();
    }

    private Match findBestExactMatch(int mask, int bassNote) {
        int bassPitchClass = ((bassNote % 12) + 12) % 12;
        Match best = null;
        for (int root = 0; root < 12; root++) {
            if ((mask & (1 << root)) == 0) {
                continue;
            }
            int rotated = rotate(mask, root);
            for (ChordTemplate template : ChordTemplates.ALL) {
                if (rotated != template.mask) {
                    continue;
                }
                Match candidate = new Match(root, template, template.noteCount() * 10, template.noteCount());
                if (best == null || isBetterExact(candidate, best, bassPitchClass)) {
                    best = candidate;
                }
            }
        }
        return best;
    }

    private boolean isBetterExact(Match candidate, Match current, int bassPitchClass) {
        boolean candidateIsBass = candidate.rootPitchClass == bassPitchClass;
        boolean currentIsBass = current.rootPitchClass == bassPitchClass;
        if (candidateIsBass != currentIsBass) {
            return candidateIsBass;
        }
        return candidate.score > current.score;
    }

    private Match findBestApproximateMatch(int mask) {
        Match best = null;
        for (int root = 0; root < 12; root++) {
            if ((mask & (1 << root)) == 0) {
                continue;
            }
            int rotated = rotate(mask, root);
            for (ChordTemplate template : ChordTemplates.ALL) {
                int matched = Integer.bitCount(rotated & template.mask);
                int missing = Integer.bitCount(template.mask & ~rotated);
                int extra = Integer.bitCount(rotated & ~template.mask);
                int score = matched * 2 - missing - extra * 2;
                if (best == null || score > best.score) {
                    best = new Match(root, template, score, matched);
                }
            }
        }
        return best;
    }

    private int rotate(int mask, int root) {
        return ((mask >> root) | (mask << (12 - root))) & 0xFFF;
    }

    private static final class Match {
        final int rootPitchClass;
        final ChordTemplate template;
        final int score;
        final int matched;

        Match(int rootPitchClass, ChordTemplate template, int score, int matched) {
            this.rootPitchClass = rootPitchClass;
            this.template = template;
            this.score = score;
            this.matched = matched;
        }
    }
}
