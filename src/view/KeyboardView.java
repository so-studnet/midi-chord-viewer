package view;

import model.KeyboardState;
import model.KeyboardStateListener;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Set;

public final class KeyboardView extends JPanel implements KeyboardStateListener {

    private static final int LOWEST_NOTE = 36;
    private static final int HIGHEST_NOTE = 96;
    private static final boolean[] IS_BLACK_KEY = {
            false, true, false, true, false, false, true, false, true, false, true, false
    };

    private volatile Set<Integer> pressedNotes = Set.of();

    public KeyboardView(KeyboardState keyboardState) {
        keyboardState.addListener(this);
        setPreferredSize(new Dimension(900, 140));
        setBackground(Color.WHITE);
    }

    @Override
    public void onKeyboardStateChanged(KeyboardState state) {
        pressedNotes = state.getPressedNotes();
        SwingUtilities.invokeLater(this::repaint);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double whiteKeyWidth = getWidth() / (double) countWhiteKeys();
        int height = getHeight();

        drawWhiteKeys(g2, whiteKeyWidth, height);
        drawBlackKeys(g2, whiteKeyWidth, height);
    }

    private int countWhiteKeys() {
        int count = 0;
        for (int note = LOWEST_NOTE; note <= HIGHEST_NOTE; note++) {
            if (!IS_BLACK_KEY[note % 12]) {
                count++;
            }
        }
        return count;
    }

    private void drawWhiteKeys(Graphics2D g2, double keyWidth, int height) {
        int whiteIndex = 0;
        for (int note = LOWEST_NOTE; note <= HIGHEST_NOTE; note++) {
            if (IS_BLACK_KEY[note % 12]) {
                continue;
            }
            int x = (int) Math.round(whiteIndex * keyWidth);
            int w = (int) Math.round(keyWidth);
            g2.setColor(pressedNotes.contains(note) ? new Color(120, 170, 255) : Color.WHITE);
            g2.fillRect(x, 0, w, height);
            g2.setColor(Color.BLACK);
            g2.drawRect(x, 0, w, height);
            whiteIndex++;
        }
    }

    private void drawBlackKeys(Graphics2D g2, double whiteKeyWidth, int height) {
        int blackHeight = (int) (height * 0.6);
        int blackWidth = (int) (whiteKeyWidth * 0.6);
        int whiteIndex = 0;
        for (int note = LOWEST_NOTE; note <= HIGHEST_NOTE; note++) {
            if (IS_BLACK_KEY[note % 12]) {
                int x = (int) Math.round(whiteIndex * whiteKeyWidth - blackWidth / 2.0);
                g2.setColor(pressedNotes.contains(note) ? new Color(60, 110, 220) : Color.BLACK);
                g2.fillRect(x, 0, blackWidth, blackHeight);
            } else {
                whiteIndex++;
            }
        }
    }
}
