package controller;

import model.KeyboardState;

import javax.sound.midi.MidiMessage;
import javax.sound.midi.Receiver;
import javax.sound.midi.ShortMessage;

public final class MidiInputController implements Receiver {

    private static final int SUSTAIN_PEDAL_CONTROLLER = 64;
    private static final int PEDAL_DOWN_THRESHOLD = 64;

    private final KeyboardState keyboardState;
    private final InternalSynthController internalSynth;

    public MidiInputController(KeyboardState keyboardState, InternalSynthController internalSynth) {
        this.keyboardState = keyboardState;
        this.internalSynth = internalSynth;
    }

    @Override
    public void send(MidiMessage message, long timeStamp) {
        if (!(message instanceof ShortMessage)) {
            return;
        }
        ShortMessage shortMessage = (ShortMessage) message;
        int command = shortMessage.getCommand();

        if (command == ShortMessage.NOTE_ON || command == ShortMessage.NOTE_OFF) {
            int note = shortMessage.getData1();
            int velocity = shortMessage.getData2();
            boolean isNoteOn = command == ShortMessage.NOTE_ON && velocity > 0;

            if (isNoteOn) {
                keyboardState.noteOn(note);
                if (internalSynth != null) {
                    internalSynth.noteOn(note, velocity);
                }
            } else {
                keyboardState.noteOff(note);
                if (internalSynth != null) {
                    internalSynth.noteOff(note);
                }
            }
        } else if (command == ShortMessage.CONTROL_CHANGE
                && shortMessage.getData1() == SUSTAIN_PEDAL_CONTROLLER) {
            boolean down = shortMessage.getData2() >= PEDAL_DOWN_THRESHOLD;
            keyboardState.sustainPedal(down);
            if (internalSynth != null) {
                internalSynth.sustainPedal(down);
            }
        }
    }

    @Override
    public void close() {
    }
}
