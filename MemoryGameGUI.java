import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.io.*;

public class MemoryGameGUI extends JFrame {

    private static int bestTime = loadBestScore();
    private static final String SCORE_FILE = "best_score.txt";

    private JLabel timeLabel;
    private int timeLeft;
    private int score = 0;
    private Timer gameTimer;
    private boolean isGameOver = false;

    private Card firstCard = null;
    private Card secondCard = null;

    private int rows, cols, totalPairs, initialLimit;

    private String[] animals = {"🐶","🐱","🐼","🐯","🐸","🐵","🐰","🦊","🦁","🐷"};
    private String[] fruits = {"🍎","🍌","🍉","🍓","🍒","🍊","🥝","🍍","🍇","🍈"};
    private String[] objects = {"📱","⌚","🎧","💡","📷","🎮","🖥","🖱","🎤","🎸"};

    public MemoryGameGUI(int rows, int cols, int pairs, int timeLimit){
        this.rows = rows;
        this.cols = cols;
        this.totalPairs = pairs;
        this.timeLeft = timeLimit;
        this.initialLimit = timeLimit;

        setTitle("Memory Card Game");
        setSize(cols * 110, rows * 130 + 120);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // UI ส่วนบน
        JLabel categoryLabel = new JLabel("", SwingConstants.CENTER);
        categoryLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
        categoryLabel.setOpaque(true);
        categoryLabel.setBackground(new Color(52, 152, 219));
        categoryLabel.setForeground(Color.WHITE);
        categoryLabel.setPreferredSize(new Dimension(0, 50));
        add(categoryLabel, BorderLayout.NORTH);

        // กระดานเกม
        JPanel board = new JPanel(new GridLayout(rows, cols, 10, 10));
        board.setBackground(new Color(255, 204, 102));
        board.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(board, BorderLayout.CENTER);

        // ส่วนล่าง
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(new Color(52, 73, 94));
        southPanel.setPreferredSize(new Dimension(0, 50));

        timeLabel = new JLabel("Time Left: " + timeLeft + " s", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 20));
        timeLabel.setForeground(Color.WHITE);
        southPanel.add(timeLabel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        // ระบบจับเวลา
        gameTimer = new Timer(1000, e -> {
            timeLeft--;
            timeLabel.setText("Time Left: " + timeLeft + " s");
            if(timeLeft <= 10) timeLabel.setForeground(Color.RED);
            if(timeLeft <= 0) {
                gameTimer.stop();
                isGameOver = true;
                handleLoss();
            }
        });
        gameTimer.start();

        Random rand = new Random();
        int category = rand.nextInt(3);
        String[] selected;
        String name;

        if(category == 0) { selected = animals; name = "Animals"; }
        else if(category == 1) { selected = fruits; name = "Fruits"; }
        else { selected = objects; name = "Objects"; }

        categoryLabel.setText("Mode: " + name);

        ArrayList<String> deck = new ArrayList<>();
        for(int i = 0; i < totalPairs; i++){
            deck.add(selected[i]);
            deck.add(selected[i]);
        }
        Collections.shuffle(deck);

        for(String s : deck){
            Card card;
            if(name.equals("Animals")) card = new AnimalCard(s);
            else if(name.equals("Fruits")) card = new FruitCard(s);
            else card = new ObjectCard(s);

            card.flip(false);

            card.addActionListener(e -> {
                if(isGameOver || (firstCard != null && secondCard != null)) return;
                if(card.isFlipped()) return;

                card.flip(true);

                if(firstCard == null){
                    firstCard = card;
                } else {
                    secondCard = card;
                    if(firstCard.getSymbol().equals(secondCard.getSymbol())){
                        score++;
                        if(score == totalPairs){
                            gameTimer.stop();
                            handleVictory();
                        }
                        firstCard = null;
                        secondCard = null;
                    } else {
                        // --- ส่วนที่เพิ่มระบบสั่น ---
                        firstCard.shake();
                        secondCard.shake();

                        Timer t = new Timer(700, ex -> {
                            firstCard.flip(false);
                            secondCard.flip(false);
                            firstCard = null;
                            secondCard = null;
                        });
                        t.setRepeats(false);
                        t.start();
                    }
                }
            });
            board.add(card);
        }
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void handleLoss() {
        ResultDialog dialog = new ResultDialog(this, false);
        dialog.setVisible(true);
        processResult(dialog.isPlayAgain());
    }

    private void handleVictory() {
        int timeUsed = initialLimit - timeLeft;
        boolean isNewBest = false;
        if(timeUsed < bestTime){
            bestTime = timeUsed;
            saveBestScore(bestTime);
            isNewBest = true;
        }
        ResultDialog dialog = new ResultDialog(this, true);
        dialog.setVisible(true);
        processResult(dialog.isPlayAgain());
    }

    private void processResult(boolean playAgain) {
        if(playAgain){
            new MemoryGameGUI(this.rows, this.cols, this.totalPairs, this.initialLimit);
            dispose();
        } else {
            new StartMenu();
            dispose();
        }
    }

    private class ResultDialog extends JDialog {
        private boolean playAgain = false;
        public ResultDialog(JFrame parent, boolean isWin) {
            super(parent, "Result", true);
            setLayout(new BorderLayout());
            setSize(350, 250);
            setLocationRelativeTo(parent);
            setUndecorated(true);
            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainPanel.setBackground(isWin ? new Color(200, 247, 197) : new Color(255, 200, 200));
            mainPanel.setBorder(BorderFactory.createLineBorder(isWin ? Color.GREEN : Color.RED, 4));
            JLabel titleLabel = new JLabel(isWin ? "VICTORY!" : "GAME OVER");
            titleLabel.setFont(new Font("Tahoma", Font.BOLD, 28));
            titleLabel.setForeground(isWin ? new Color(39, 174, 96) : Color.RED);
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            JPanel bp = new JPanel(); bp.setOpaque(false);
            JButton y = new JButton("Play Again");
            y.addActionListener(e -> { playAgain = true; dispose(); });
            JButton n = new JButton("Menu");
            n.addActionListener(e -> { playAgain = false; dispose(); });
            bp.add(y); bp.add(n);
            mainPanel.add(Box.createVerticalStrut(30));
            mainPanel.add(titleLabel);
            mainPanel.add(Box.createVerticalStrut(20));
            mainPanel.add(bp);
            add(mainPanel, BorderLayout.CENTER);
        }
        public boolean isPlayAgain() { return playAgain; }
    }

    private static int loadBestScore() {
        try (BufferedReader br = new BufferedReader(new FileReader(SCORE_FILE))) {
            return Integer.parseInt(br.readLine());
        } catch (Exception e) { return 999; }
    }

    private void saveBestScore(int score) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(SCORE_FILE))) {
            pw.println(score);
        } catch (IOException e) { e.printStackTrace(); }
    }
}


