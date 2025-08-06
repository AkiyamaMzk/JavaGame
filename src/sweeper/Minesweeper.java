package sweeper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Minesweeper {
    public static void main(String[] args) {
        // 创建框架
        JFrame jFrame = new JFrame("Minesweeper");
        jFrame.setSize(800, 600);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 设置窗口关闭时退出程序

        // 创建 Minefield 对象，用于管理地雷和数字
        Minefield minefield = new Minefield(12, 16, 40); // 12 行 16 列，40 个地雷

        // 创建面板并设置布局
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new GridLayout(12, 16)); // 12x16 网格

        // 创建按钮并添加到面板
        JButton[] buttons = new JButton[192]; // 存储所有按钮
        boolean[] isFlagged = new boolean[192]; // 用来记录哪些按钮被标记为地雷

        for (int i = 0; i < 192; i++) {
            JButton jButton = new JButton();
            jButton.setPreferredSize(new Dimension(40, 40));  // 设置按钮大小
            buttons[i] = jButton;  // 保存按钮引用
            final int index = i;  // 用于传递按钮的索引

            // 为每个按钮添加鼠标点击事件监听器
            jButton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (!jButton.isEnabled()) return;  // 禁用状态下不处理点击
                    if (e.getButton() == MouseEvent.BUTTON3) { // 右键点击
                        System.out.println("点击了右键！");
                        if (!isFlagged[index]) {  // 如果没有被标记
                            jButton.setText("🚩");  // 显示旗帜标记
                            isFlagged[index] = true;  // 标记为已标记
                        } else {  // 如果已经被标记，取消标记
                            jButton.setText("");
                            isFlagged[index] = false;  // 取消标记
                        }
                    } else if (e.getButton() == MouseEvent.BUTTON1) { // 左键点击
                        System.out.println("点击了左键！");
                        if (minefield.isMine(index)) {  // 如果是地雷
                            jButton.setText("💣");  // 显示地雷
                            jButton.setBackground(Color.RED); // 改变背景颜色
                            JOptionPane.showMessageDialog(jFrame, "Game Over! You hit a mine.");
                        } else {
                            int adjacentMines = minefield.getAdjacentMines(index);  // 获取周围的地雷数量
                            if (adjacentMines > 0) {
                                jButton.setText(String.valueOf(adjacentMines));  // 显示周围地雷数
                            } else {
                                jButton.setText("");  // 如果没有地雷，显示为空
                            }
                            jButton.setBackground(Color.LIGHT_GRAY);
                            jButton.setEnabled(false);  // 禁用按钮，防止重复点击
                        }
                    }
                }
            });

            jPanel.add(jButton);
        }
        //点亮第一个格子
        buttons[minefield.getFirstButton()].setBackground(Color.GREEN);


        // 将面板添加到框架
        jFrame.add(jPanel);
        jFrame.setVisible(true);
    }
}
