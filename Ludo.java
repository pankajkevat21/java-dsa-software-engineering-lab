import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** A small playable Swing version of Ludo. The classes below are the OOP model. */
public class Ludo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LudoFrame().setVisible(true));
    }
}

enum PlayerColor {
    RED(new Color(220, 60, 60)), GREEN(new Color(60, 170, 85)),
    YELLOW(new Color(240, 190, 40)), BLUE(new Color(70, 120, 220));
    final Color paint;
    PlayerColor(Color paint) { this.paint = paint; }
}

class Pawn {
    private final int number;
    private int position = -1; // -1 means home yard
    Pawn(int number) { this.number = number; }
    public int getNumber() { return number; }
    public int getPosition() { return position; }
    public boolean isAtHome() { return position == -1; }
    public void move(int diceValue) {
        if (position == -1 && diceValue == 6) position = 0;
        else if (position >= 0) position = Math.min(51, position + diceValue);
    }
}

class Player {
    private final String name;
    private final PlayerColor color;
    private final List<Pawn> pawns = new ArrayList<>();
    Player(String name, PlayerColor color) {
        this.name = name; this.color = color;
        for (int i = 1; i <= 4; i++) pawns.add(new Pawn(i));
    }
    public String getName() { return name; }
    public PlayerColor getColor() { return color; }
    public List<Pawn> getPawns() { return pawns; }
}

class Dice {
    private final Random random = new Random();
    public int roll() { return random.nextInt(6) + 1; }
}

class LudoGame {
    private final List<Player> players = List.of(
            new Player("Red", PlayerColor.RED), new Player("Green", PlayerColor.GREEN),
            new Player("Yellow", PlayerColor.YELLOW), new Player("Blue", PlayerColor.BLUE));
    private final Dice dice = new Dice();
    private int currentPlayer;

    public int rollAndMove() {
        int value = dice.roll();
        for (Pawn pawn : players.get(currentPlayer).getPawns()) {
            if (!pawn.isAtHome() || value == 6) { pawn.move(value); break; }
        }
        if (value != 6) currentPlayer = (currentPlayer + 1) % players.size();
        return value;
    }
    public List<Player> getPlayers() { return players; }
    public Player getCurrentPlayer() { return players.get(currentPlayer); }
}

class LudoFrame extends JFrame {
    private final LudoGame game = new LudoGame();
    private final BoardPanel board = new BoardPanel(game);
    private final JLabel message = new JLabel("Red's turn - click Roll Dice", SwingConstants.CENTER);

    LudoFrame() {
        super("Ludo - OOP Practice");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        add(board, BorderLayout.CENTER);
        JButton roll = new JButton("Roll Dice");
        roll.addActionListener(event -> {
            int value = game.rollAndMove();
            message.setText("Rolled " + value + " | Next: " + game.getCurrentPlayer().getName()
                    + (value == 6 ? " (same player gets another turn)" : ""));
            board.repaint();
        });
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(message, BorderLayout.CENTER); bottom.add(roll, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);
        setSize(700, 760); setLocationRelativeTo(null);
    }
}

class BoardPanel extends JPanel {
    private final LudoGame game;
    private static final int SIZE = 15;
    BoardPanel(LudoGame game) { this.game = game; setBackground(Color.WHITE); }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        int cell = Math.min(getWidth(), getHeight()) / SIZE;
        int left = (getWidth() - cell * SIZE) / 2, top = (getHeight() - cell * SIZE) / 2;
        drawYards(g, left, top, cell); drawTrack(g, left, top, cell); drawCenter(g, left, top, cell); drawPawns(g, left, top, cell);
    }

    private void drawYards(Graphics2D g, int x, int y, int cell) {
        fill(g, x, y, cell * 6, cell * 6, PlayerColor.RED.paint);
        fill(g, x + cell * 9, y, cell * 6, cell * 6, PlayerColor.GREEN.paint);
        fill(g, x, y + cell * 9, cell * 6, cell * 6, PlayerColor.YELLOW.paint);
        fill(g, x + cell * 9, y + cell * 9, cell * 6, cell * 6, PlayerColor.BLUE.paint);
        for (int row : new int[]{1, 4, 10, 13}) for (int col : new int[]{1, 4, 10, 13}) {
            g.setColor(Color.WHITE); g.fillOval(x + col * cell + 4, y + row * cell + 4, cell - 8, cell - 8);
        }
    }

    private void drawTrack(Graphics2D g, int x, int y, int cell) {
        g.setColor(new Color(245, 245, 245));
        for (int i = 6; i <= 8; i++) {
            for (int j = 0; j < SIZE; j++) square(g, x + j * cell, y + i * cell, cell);
            for (int j = 0; j < SIZE; j++) square(g, x + i * cell, y + j * cell, cell);
        }
    }

    private void drawCenter(Graphics2D g, int x, int y, int cell) {
        g.setColor(PlayerColor.RED.paint); g.fillRect(x + 6 * cell, y + 6 * cell, cell, cell * 3);
        g.setColor(PlayerColor.GREEN.paint); g.fillRect(x + 8 * cell, y + 6 * cell, cell, cell * 3);
        g.setColor(PlayerColor.YELLOW.paint); g.fillRect(x + 6 * cell, y + 8 * cell, cell * 3, cell);
        g.setColor(PlayerColor.BLUE.paint); g.fillRect(x + 6 * cell, y + 6 * cell, cell * 3, cell);
        g.setColor(Color.WHITE); g.fillOval(x + 7 * cell, y + 7 * cell, cell, cell);
    }

    private void drawPawns(Graphics2D g, int x, int y, int cell) {
        for (Player player : game.getPlayers()) for (Pawn pawn : player.getPawns()) {
            int[] point = pointFor(player, pawn, x, y, cell);
            g.setColor(player.getColor().paint); g.fillOval(point[0] + 7, point[1] + 7, cell - 14, cell - 14);
            g.setColor(Color.BLACK); g.drawString(String.valueOf(pawn.getNumber()), point[0] + cell / 2 - 3, point[1] + cell / 2 + 5);
        }
    }

    private int[] pointFor(Player player, Pawn pawn, int x, int y, int cell) {
        if (pawn.isAtHome()) {
            int[][] home = {{1, 1}, {10, 1}, {1, 10}, {10, 10}};
            int[] h = home[player.getColor().ordinal()];
            return new int[]{x + (h[0] + (pawn.getNumber() % 2 == 0 ? 3 : 0)) * cell,
                    y + (h[1] + (pawn.getNumber() > 2 ? 3 : 0)) * cell};
        }
        int p = pawn.getPosition();
        int[][] path = {{6,0},{7,0},{8,0},{9,0},{10,0},{11,0},{12,0},{13,0},{14,0},{14,1},{14,2},{14,3},{14,4},{14,5},{14,6},{14,7},{14,8},{14,9},{14,10},{14,11},{14,12},{14,13},{14,14},{13,14},{12,14},{11,14},{10,14},{9,14},{8,14},{7,14},{6,14},{5,14},{4,14},{3,14},{2,14},{1,14},{0,14},{0,13},{0,12},{0,11},{0,10},{0,9},{0,8},{0,7},{0,6},{1,6},{2,6},{3,6},{4,6},{5,6},{6,6},{7,6},{8,6}};
        return new int[]{x + path[p][0] * cell, y + path[p][1] * cell};
    }

    private void fill(Graphics2D g, int x, int y, int width, int height, Color color) { g.setColor(color); g.fillRect(x, y, width, height); }
    private void square(Graphics2D g, int x, int y, int size) { g.fillRect(x, y, size, size); g.setColor(Color.WHITE); g.drawRect(x, y, size, size); g.setColor(new Color(245, 245, 245)); }
}
