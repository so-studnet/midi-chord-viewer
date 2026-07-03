package controller;

import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Synthesizer;

public final class InternalSynthController {

    private static final int SUSTAIN_PEDAL_CONTROLLER = 64;

    private final Synthesizer synthesizer;
    private final MidiChannel channel;

    public InternalSynthController() throws MidiUnavailableException {
        synthesizer = MidiSystem.getSynthesizer();
        synthesizer.open();
        channel = synthesizer.getChannels()[0];
    }

    public void noteOn(int midiNote, int velocity) {
        channel.noteOn(midiNote, velocity);
    }

    public void noteOff(int midiNote) {
        channel.noteOff(midiNote);
    }

    public void sustainPedal(boolean down) {
        channel.controlChange(SUSTAIN_PEDAL_CONTROLLER, down ? 127 : 0);
    }

    public void close() {
        synthesizer.close();
    }
}
