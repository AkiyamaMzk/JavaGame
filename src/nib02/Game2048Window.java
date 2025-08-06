package nib02;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Game2048Window extends JFrame {
    private static final int SIZE = 4;
    private int[][] board = new int[SIZE][SIZE];
    private Random random = new Random();
    private BufferedImage offscreenImage;
    private Graphics offscreenGraphics;

    public static void main(String[] args) {
        // 创建并显示游戏窗口
        Game2048Window game = new Game2048Window();
        game.setVisible(true);
    }

    public Game2048Window() {
        setTitle("2048");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // 居中显示窗口
        setResizable(false);

        // 启用双缓冲
        createOffscreenBuffer();

        // 添加键盘事件监听
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_W) {
                    moveUp();
                } else if (e.getKeyCode() == KeyEvent.VK_A) {
                    moveLeft();
                } else if (e.getKeyCode() == KeyEvent.VK_S) {
                    moveDown();
                } else if (e.getKeyCode() == KeyEvent.VK_D) {
                    moveRight();
                }

                if (e.getKeyCode() == KeyEvent.VK_Q) {
                    System.exit(0); // 按 'Q' 退出游戏
                }

                addRandomTile();  // 每次移动后生成一个新数字
                repaint(); // 移动完成后重新绘制棋盘
            }
        });

        initializeBoard(); // 初始化棋盘
    }

    // 初始化棋盘
    private void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = 0;
            }
        }
        addRandomTile();
        addRandomTile();
    }

    // 随机生成2或4的格子
    private void addRandomTile() {
        int row, col;
        do {
            row = random.nextInt(SIZE);
            col = random.nextInt(SIZE);
        } while (board[row][col] != 0);
        board[row][col] = random.nextInt(10) == 0 ? 4 : 2;
    }

    // 创建双缓冲区
    private void createOffscreenBuffer() {
        // 确保缓冲图像的大小与窗口大小一致
        offscreenImage = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        offscreenGraphics = offscreenImage.getGraphics();
    }

    // 绘制棋盘
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 如果缓冲区的大小与窗口大小不匹配，重新调整缓冲区
        if (offscreenImage.getWidth() != getWidth() || offscreenImage.getHeight() != getHeight()) {
            createOffscreenBuffer();
        }

        // 先清空屏幕
        offscreenGraphics.clearRect(0, 0, getWidth(), getHeight());
        drawBoard(offscreenGraphics);

        // 将缓冲图像绘制到屏幕上
        g.drawImage(offscreenImage, 0, 0, null);
    }

    // 绘制棋盘的方法
    private void drawBoard(Graphics g) {
        int tileSize = 80;  // 每个格子的大小
        g.setColor(new Color(187, 173, 160));
        g.fillRect(50, 50, SIZE * tileSize, SIZE * tileSize);  // 绘制背景

        // 绘制格子
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int value = board[i][j];
                g.setColor(value == 0 ? Color.LIGHT_GRAY : getTileColor(value)); // 设置格子的颜色
                g.fillRect(50 + j * tileSize, 50 + i * tileSize, tileSize, tileSize);  // 绘制格子

                if (value != 0) {
                    g.setColor(Color.WHITE);
                    g.setFont(new Font("Arial", Font.BOLD, 36));
                    String text = String.valueOf(value);
                    FontMetrics fm = g.getFontMetrics();
                    int x = 50 + j * tileSize + (tileSize - fm.stringWidth(text)) / 2;
                    int y = 50 + i * tileSize + (tileSize + fm.getHeight()) / 2 - 5;
                    g.drawString(text, x, y);  // 绘制数字
                }
            }
        }
    }

    // 根据值返回对应的格子颜色
    private Color getTileColor(int value) {
        switch (value) {
            case 2: return new Color(238, 228, 218);
            case 4: return new Color(237, 224, 200);
            case 8: return new Color(242, 177, 121);
            case 16: return new Color(245, 149, 99);
            case 32: return new Color(246, 124, 95);
            case 64: return new Color(246, 94, 59);
            case 128: return new Color(237, 207, 114);
            case 256: return new Color(237, 204, 97);
            case 512: return new Color(237, 200, 80);
            case 1024: return new Color(237, 197, 63);
            case 2048: return new Color(237, 194, 46);
            default: return new Color(204, 192, 179);
        }
    }

    // 向上移动
    private void moveUp() {
        for (int col = 0; col < SIZE; col++) {
            int[] newCol = new int[SIZE];
            int insertPos = 0;
            for (int row = 0; row < SIZE; row++) {
                if (board[row][col] != 0) {
                    int value = board[row][col];
                    if (newCol[insertPos] == value) {
                        newCol[insertPos] = value * 2;
                        insertPos++;
                    } else if (newCol[insertPos] == 0) {
                        newCol[insertPos] = value;
                    } else {
                        insertPos++;
                        newCol[insertPos] = value;
                    }
                }
            }
            for (int row = 0; row < SIZE; row++) {
                board[row][col] = newCol[row];
            }
        }
    }

    // 向下移动
    private void moveDown() {
        for (int col = 0; col < SIZE; col++) {
            int[] newCol = new int[SIZE];
            int insertPos = SIZE - 1;
            for (int row = SIZE - 1; row >= 0; row--) {
                if (board[row][col] != 0) {
                    int value = board[row][col];
                    if (newCol[insertPos] == value) {
                        newCol[insertPos] = value * 2;
                        insertPos--;
                    } else if (newCol[insertPos] == 0) {
                        newCol[insertPos] = value;
                    } else {
                        insertPos--;
                        newCol[insertPos] = value;
                    }
                }
            }
            for (int row = 0; row < SIZE; row++) {
                board[row][col] = newCol[row];
            }
        }
    }

    // 向左移动
    private void moveLeft() {
        for (int row = 0; row < SIZE; row++) {
            int[] newRow = new int[SIZE];
            int insertPos = 0;
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] != 0) {
                    int value = board[row][col];
                    if (newRow[insertPos] == value) {
                        newRow[insertPos] = value * 2;
                        insertPos++;
                    } else if (newRow[insertPos] == 0) {
                        newRow[insertPos] = value;
                    } else {
                        insertPos++;
                        newRow[insertPos] = value;
                    }
                }
            }
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = newRow[col];
            }
        }
    }

    // 向右移动
    private void moveRight() {
        for (int row = 0; row < SIZE; row++) {
            int[] newRow = new int[SIZE];
            int insertPos = SIZE - 1;
            for (int col = SIZE - 1; col >= 0; col--) {
                if (board[row][col] != 0) {
                    int value = board[row][col];
                    if (newRow[insertPos] == value) {
                        newRow[insertPos] = value * 2;
                        insertPos--;
                    } else if (newRow[insertPos] == 0) {
                        newRow[insertPos] = value;
                    } else {
                        insertPos--;
                        newRow[insertPos] = value;
                    }
                }
            }
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = newRow[col];
            }
        }
    }
}
