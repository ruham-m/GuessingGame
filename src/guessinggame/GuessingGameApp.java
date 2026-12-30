package guessinggame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class GuessingGameApp extends JFrame {

    private static final Color NAVY    = new Color(20, 40, 80);
    private static final Color GOLD    = new Color(218, 165, 32);
    private static final Color CREAM   = new Color(252, 248, 230);
    private static final Color GREEN   = new Color(34, 139, 34);
    private static final Color RED     = new Color(178, 34, 34);
    private static final Color WARN    = new Color(255, 140, 0);

    private GameLogic game;

    private final JComboBox<DifficultyLevel> levelBox =
            new JComboBox<>(DifficultyLevel.values());
    private final JTextField guessField = new JTextField(8);
    private final JButton guessBtn      = new JButton("Guess");
    private final JButton replayBtn     = new JButton("Replay");
    private final JButton quitBtn       = new JButton("Quit");

    private final JLabel hintLabel      = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel proximityLabel = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel countLabel     = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel leftLabel      = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel rangeLabel     = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel statusBar      = new JLabel("Ready.");

    private final BannerPanel banner = new BannerPanel();

    public GuessingGameApp() {
        super("Number Guessing Game — multilevel");
        setIconImage(IconFactory.appIcon().getImage());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(640, 520);
        setLocationRelativeTo(null);
        buildUI();
        game = new GameLogic((DifficultyLevel) levelBox.getSelectedItem());
        refresh();
    }

    private void buildUI() {
        setLayout(new BorderLayout());
        add(banner, BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildSouth(), BorderLayout.SOUTH);

        guessBtn.addActionListener(e -> onGuess());
        replayBtn.addActionListener(e -> onReplay());
        quitBtn.addActionListener(e -> System.exit(0));
        levelBox.addActionListener(e -> onLevelChange());
        guessField.addActionListener(e -> onGuess());

        getRootPane().setDefaultButton(guessBtn);
        getRootPane().registerKeyboardAction(e -> onReplay(),
                KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private JPanel buildCenter() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(CREAM);
        p.setBorder(new EmptyBorder(15, 25, 15, 25));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0;
        p.add(boldLabel("Difficulty:"), c);
        c.gridx = 1;
        levelBox.setBackground(Color.WHITE);
        p.add(levelBox, c);

        c.gridx = 0; c.gridy = 1;
        p.add(boldLabel("Range:"), c);
        c.gridx = 1;
        rangeLabel.setHorizontalAlignment(SwingConstants.LEFT);
        rangeLabel.setForeground(NAVY);
        p.add(rangeLabel, c);

        c.gridx = 0; c.gridy = 2;
        p.add(boldLabel("Your guess:"), c);
        c.gridx = 1;
        JPanel guessRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        guessRow.setOpaque(false);
        guessField.setFont(guessField.getFont().deriveFont(Font.BOLD, 16f));
        guessRow.add(guessField);
        styleButton(guessBtn, GREEN);
        guessBtn.setIcon(IconFactory.target(16));
        guessRow.add(guessBtn);
        p.add(guessRow, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        hintLabel.setFont(hintLabel.getFont().deriveFont(Font.BOLD, 18f));
        hintLabel.setForeground(NAVY);
        p.add(hintLabel, c);

        c.gridy = 4;
        proximityLabel.setFont(proximityLabel.getFont().deriveFont(Font.ITALIC, 14f));
        proximityLabel.setForeground(new Color(80, 80, 80));
        p.add(proximityLabel, c);

        c.gridy = 5;
        countLabel.setForeground(NAVY);
        countLabel.setFont(countLabel.getFont().deriveFont(Font.BOLD, 15f));
        p.add(countLabel, c);

        c.gridy = 6;
        leftLabel.setForeground(NAVY);
        leftLabel.setFont(leftLabel.getFont().deriveFont(Font.BOLD, 17f));
        leftLabel.setOpaque(true);
        leftLabel.setBackground(new Color(255, 245, 200));
        leftLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        p.add(leftLabel, c);

        c.gridy = 7;
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        btnRow.setOpaque(false);
        styleButton(replayBtn, GOLD);
        replayBtn.setIcon(IconFactory.replay(16));
        styleButton(quitBtn, RED);
        quitBtn.setIcon(IconFactory.cross(16));
        btnRow.add(replayBtn);
        btnRow.add(quitBtn);
        p.add(btnRow, c);

        return p;
    }

    private JPanel buildSouth() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(NAVY);
        p.setBorder(new EmptyBorder(6, 12, 6, 12));
        statusBar.setForeground(GOLD);
        p.add(statusBar, BorderLayout.WEST);
        JLabel hint = new JLabel("Enter = Guess     F2 = Replay");
        hint.setForeground(new Color(220, 220, 220));
        p.add(hint, BorderLayout.EAST);
        return p;
    }

    private JLabel boldLabel(String s) {
        JLabel l = new JLabel(s);
        l.setForeground(NAVY);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 13f));
        return l;
    }

    private void styleButton(JButton b, Color bg) {
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);   // honour our bg under any L&F
        b.setOpaque(true);
        b.setFont(b.getFont().deriveFont(Font.BOLD, 15f));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg.darker(), 1),
                new EmptyBorder(8, 18, 8, 18)));
    }

    private void onLevelChange() {
        DifficultyLevel sel = (DifficultyLevel) levelBox.getSelectedItem();
        if (sel != null && sel != game.getLevel()) {
            int ok = JOptionPane.showConfirmDialog(this,
                    "Switch to " + sel.getLabel() + " and start a new round?",
                    "Change difficulty",
                    JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                game.startNewGame(sel);
                hintLabel.setText("New " + sel.getLabel() + " game. Good luck!");
                proximityLabel.setText(" ");
                refresh();
            } else {
                levelBox.setSelectedItem(game.getLevel());
            }
        }
    }

    private void onGuess() {
        GameLogic.GuessResponse r = game.submitGuess(guessField.getText());
        switch (r.result) {
            case INVALID:
                statusBar.setText(r.hint);
                JOptionPane.showMessageDialog(this, r.hint, "Invalid input",
                        JOptionPane.WARNING_MESSAGE);
                break;
            case TOO_LOW:
            case TOO_HIGH:
                hintLabel.setForeground(r.result == GameLogic.Result.TOO_LOW
                        ? new Color(0, 100, 0) : new Color(139, 0, 0));
                hintLabel.setText(r.hint);
                proximityLabel.setText(r.proximity);
                statusBar.setText("Keep going.");
                break;
            case WIN:
                hintLabel.setForeground(GREEN);
                hintLabel.setText(r.hint);
                proximityLabel.setText(" ");
                statusBar.setText("Game won.");
                showAward(r);
                guessBtn.setEnabled(false);
                break;
            case LOST:
                hintLabel.setForeground(RED);
                hintLabel.setText(r.hint);
                proximityLabel.setText(" ");
                statusBar.setText("Game over.");
                JOptionPane.showMessageDialog(this,
                        "You have lost the game!\n\nThe number was "
                                + game.getSecret() + ".",
                        "Game Over", JOptionPane.ERROR_MESSAGE);
                guessBtn.setEnabled(false);
                break;
        }
        guessField.selectAll();
        refresh();
        warnIfLow(r.guessesLeft);
    }

    private void warnIfLow(int left) {
        if (game.isGameOver() || left <= 0) return;
        if (left <= 3) {
            leftLabel.setForeground(WARN);
            statusBar.setText("Warning: only " + left + " guess(es) left!");
            if (left == 1) {
                JOptionPane.showMessageDialog(this,
                        "Careful — this is your LAST guess!",
                        "Last chance", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            leftLabel.setForeground(NAVY);
        }
    }

    private void showAward(GameLogic.GuessResponse r) {
        String msg = "<html><div style='text-align:center;'>"
                + "<h2 style='color:#1f6f1f;'>" + r.award + "</h2>"
                + "You won in <b>" + r.guessesUsed + "</b> guess(es)."
                + "<br>The number was <b>" + game.getSecret() + "</b>."
                + "</div></html>";
        JOptionPane.showMessageDialog(this, msg, "Winner!",
                JOptionPane.INFORMATION_MESSAGE, IconFactory.trophy(48));
    }

    private void onReplay() {
        game.startNewGame((DifficultyLevel) levelBox.getSelectedItem());
        hintLabel.setForeground(NAVY);
        hintLabel.setText("New game started — guess a number between 1 and 1000.");
        proximityLabel.setText(" ");
        statusBar.setText("Ready.");
        guessBtn.setEnabled(true);
        guessField.setText("");
        guessField.requestFocusInWindow();
        refresh();
    }

    private void refresh() {
        DifficultyLevel lv = game.getLevel();
        rangeLabel.setText(game.getMin() + " – " + game.getMax()
                + "    (max " + lv.getMaxGuesses() + " guesses, level: " + lv.getLabel() + ")");
        countLabel.setText("Guesses used: " + game.getGuessesUsed());
        leftLabel.setText("Guesses left: " + game.getGuessesLeft());
        banner.repaint();
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo lf : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(lf.getName())) {
                    UIManager.setLookAndFeel(lf.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception e2) { /* keep default */ }
        }
        SwingUtilities.invokeLater(() -> new GuessingGameApp().setVisible(true));
    }

    static class BannerPanel extends JPanel {
        BannerPanel() { setPreferredSize(new Dimension(0, 70)); }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setPaint(new GradientPaint(0, 0, NAVY, w, 0, new Color(40, 80, 140)));
            g2.fillRect(0, 0, w, h);
            g2.setColor(GOLD);
            g2.fillRect(0, h - 4, w, 4);
            g2.setColor(Color.WHITE);
            g2.setFont(getFont().deriveFont(Font.BOLD, 22f));
            g2.drawString("Number Guessing Game", 70, 30);
            g2.setFont(getFont().deriveFont(Font.ITALIC, 12f));
            g2.setColor(new Color(230, 230, 230));
            g2.drawString("Pick a level, guess between 1 and 1000, win an award!", 70, 50);
            IconFactory.trophy(36).paintIcon(this, g2, 18, 17);
            g2.dispose();
        }
    }
}
