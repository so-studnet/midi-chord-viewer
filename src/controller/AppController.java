package controller;

import model.ChordAnalyzer;
import model.KeyboardState;
import view.DeviceSelectionDialog;
import view.MainFrame;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.List;

public final class AppController {

    public void start() {
        SwingUtilities.invokeLater(this::startOnEdt);
    }

    private void startOnEdt() {
        List<MidiDevice.Info> inputDevices = findInputDeviceInfos();
        if (inputDevices.isEmpty()) {
            JOptionPane.showMessageDialog(null, "MIDI入力デバイスが見つかりませんでした。");
            return;
        }

        MidiDevice.Info selected = DeviceSelectionDialog.selectDevice(null, inputDevices);
        if (selected == null) {
            return;
        }

        try {
            connectAndShow(selected);
        } catch (MidiUnavailableException e) {
            JOptionPane.showMessageDialog(null, "MIDIデバイスに接続できませんでした: " + e.getMessage());
        }
    }

    private void connectAndShow(MidiDevice.Info info) throws MidiUnavailableException {
        MidiDevice device = MidiSystem.getMidiDevice(info);
        device.open();

        KeyboardState keyboardState = new KeyboardState();
        ChordAnalyzer chordAnalyzer = new ChordAnalyzer();
        InternalSynthController internalSynth = createInternalSynth();
        MidiInputController inputController = new MidiInputController(keyboardState, internalSynth);

        device.getTransmitter().setReceiver(inputController);

        MainFrame frame = new MainFrame(keyboardState, chordAnalyzer, info.getName());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private InternalSynthController createInternalSynth() {
        try {
            return new InternalSynthController();
        } catch (MidiUnavailableException e) {
            JOptionPane.showMessageDialog(null, "内蔵音源を開始できませんでした: " + e.getMessage());
            return null;
        }
    }

    private List<MidiDevice.Info> findInputDeviceInfos() {
        List<MidiDevice.Info> result = new ArrayList<>();
        for (MidiDevice.Info info : MidiSystem.getMidiDeviceInfo()) {
            try {
                MidiDevice device = MidiSystem.getMidiDevice(info);
                if (device.getMaxTransmitters() != 0) {
                    result.add(info);
                }
            } catch (MidiUnavailableException ignored) {
            }
        }
        return result;
    }
}
