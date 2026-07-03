package view;

import model.ChordAnalyzer;
import model.KeyboardState;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

public final class MainFrame extends JFrame {

    public MainFrame(KeyboardState keyboardState, ChordAnalyzer chordAnalyzer, String deviceName) {
        super("MIDIコード解析ビューア");

        setLayout(new BorderLayout());

        JLabel deviceLabel = new JLabel("接続中: " + deviceName, SwingConstants.CENTER);
        add(deviceLabel, BorderLayout.NORTH);

        ChordDisplayView chordDisplayView = new ChordDisplayView(keyboardState, chordAnalyzer);
        add(chordDisplayView, BorderLayout.CENTER);

        KeyboardView keyboardView = new KeyboardView(keyboardState);
        add(keyboardView, BorderLayout.SOUTH);

        setSize(1000, 400);
        setLocationRelativeTo(null);
    }
}
