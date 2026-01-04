import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class MayinTarlasi extends JFrame implements ActionListener {
    private final int B = 10;
    private final int M = 15;
    private JButton[][] btn = new JButton[B][B];
    private int[][] t = new int[B][B];
    private boolean[][] a = new boolean[B][B];
    private boolean bitti = false;

    public MayinTarlasi() {
        setTitle("Mayın Tarlası");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(B, B));

        Random r = new Random();
        int yer = 0;
        while (yer < M) {
            int x = r.nextInt(B), y = r.nextInt(B);
            if (t[x][y] != -1) { t[x][y] = -1; yer++; }
        }

        for (int i = 0; i < B; i++) {
            for (int j = 0; j < B; j++) {
                if (t[i][j] == -1) continue;
                int say = 0;
                for (int x = -1; x <= 1; x++) {
                    for (int y = -1; y <= 1; y++) {
                        int ni = i + x, nj = j + y;
                        if (ni >= 0 && ni < B && nj >= 0 && nj < B && t[ni][nj] == -1) say++;
                    }
                }
                t[i][j] = say;
            }
        }

        for (int i = 0; i < B; i++) {
            for (int j = 0; j < B; j++) {
                btn[i][j] = new JButton();
                btn[i][j].addActionListener(this);
                add(btn[i][j]);
            }
        }
        setVisible(true);
    }

    public void ac(int i, int j) {
        if (i < 0 || i >= B || j < 0 || j >= B || a[i][j]) return;
        a[i][j] = true;
        btn[i][j].setEnabled(false);
        if (t[i][j] > 0) {
            btn[i][j].setText(String.valueOf(t[i][j]));
        } else if (t[i][j] == 0) {
            for (int x = -1; x <= 1; x++)
                for (int y = -1; y <= 1; y++) ac(i + x, j + y);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (bitti) return;
        for (int i = 0; i < B; i++) {
            for (int j = 0; j < B; j++) {
                if (e.getSource() == btn[i][j]) {
                    if (t[i][j] == -1) {
                        bitti = true;
                        JOptionPane.showMessageDialog(this, "Mayın! Oyun Bitti.");
                        System.exit(0);
                    } else {
                        ac(i, j);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        new MayinTarlasi();
    }
}