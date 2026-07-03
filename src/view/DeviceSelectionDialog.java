package view;

import javax.sound.midi.MidiDevice;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.util.List;

public final class DeviceSelectionDialog {

    public static MidiDevice.Info selectDevice(Component parent, List<MidiDevice.Info> devices) {
        String[] names = devices.stream().map(MidiDevice.Info::getName).toArray(String[]::new);
        String chosen = (String) JOptionPane.showInputDialog(
                parent,
                "使用するMIDI入力デバイスを選択してください",
                "MIDIデバイス選択",
                JOptionPane.PLAIN_MESSAGE,
                null,
                names,
                names.length > 0 ? names[0] : null);

        if (chosen == null) {
            return null;
        }
        for (MidiDevice.Info info : devices) {
            if (info.getName().equals(chosen)) {
                return info;
            }
        }
        return null;
    }

    private DeviceSelectionDialog() {
    }
}
