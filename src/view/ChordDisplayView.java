package view;

import model.Chord;
import model.ChordAnalyzer;
import model.KeyboardState;
import model.KeyboardStateListener;
import model.NoteNames;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.Set;

public final class ChordDisplayView extends JPanel implements KeyboardStateListener {

    private final ChordAnalyzer chordAnalyzer;
    private final JLabel chordLabel = new JLabel("-", SwingConstants.CENTER);
    private final JLabel notesLabel = new JLabel(" ", SwingConstants.CENTER);

    public ChordDisplayView(KeyboardState keyboardState, ChordAnalyzer chordAnalyzer) {
        this.chordAnalyzer = chordAnalyzer;
        keyboardState.addListener(this);

        setLayout(new BorderLayout());
        chordLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 48));
        notesLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        add(chordLabel, BorderLayout.CENTER);
        add(notesLabel, BorderLayout.SOUTH);
    }

    @Override
    public void onKeyboardStateChanged(KeyboardState state) {
        Set<Integer> pressedNotes = state.getPressedNotes();
        Chord chord = chordAnalyzer.analyze(pressedNotes);
        String notesText = pressedNotes.isEmpty() ? " " : notesText(pressedNotes);

        SwingUtilities.invokeLater(() -> {
            chordLabel.setText(chord.label);
            notesLabel.setText(notesText);
        });
    }

    private String notesText(Set<Integer> notes) {
        StringBuilder sb = new StringBuilder();
        for (int note : notes) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(NoteNames.fullName(note));
        }
        return sb.toString();
    }
}
