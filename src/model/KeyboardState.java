package model;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;

public final class KeyboardState {
    private final Set<Integer> physicalNotes = new TreeSet<>();
    private final Set<Integer> soundingNotes = new TreeSet<>();
    private final CopyOnWriteArrayList<KeyboardStateListener> listeners = new CopyOnWriteArrayList<>();
    private boolean sustainPedalDown;

    public synchronized void noteOn(int midiNote) {
        physicalNotes.add(midiNote);
        soundingNotes.add(midiNote);
        fireChanged();
    }

    public synchronized void noteOff(int midiNote) {
        physicalNotes.remove(midiNote);
        if (!sustainPedalDown) {
            soundingNotes.remove(midiNote);
        }
        fireChanged();
    }

    public synchronized void sustainPedal(boolean down) {
        sustainPedalDown = down;
        if (!down) {
            soundingNotes.retainAll(physicalNotes);
        }
        fireChanged();
    }

    public synchronized Set<Integer> getPressedNotes() {
        return Collections.unmodifiableSet(new TreeSet<>(soundingNotes));
    }

    public void addListener(KeyboardStateListener listener) {
        listeners.add(listener);
    }

    private void fireChanged() {
        for (KeyboardStateListener listener : listeners) {
            listener.onKeyboardStateChanged(this);
        }
    }
}
