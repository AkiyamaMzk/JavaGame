package doragon;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

public class GamePanel extends JPanel implements KeyListener {
    private BufferedImage backGroundImage;
    private BufferedImage dinosaurRunImage;
    private BufferedImage dinosaurJumpImage;
    private BufferedImage catusImage;
    private BufferedImage[] runFrames;
    private BufferedImage[] jumpFrames;
    private int currentRunFrame = 0;
    private int currentJumpFrame = 0;
    private boolean isJump = false;
    private int playY = 450;
    private int backGroundX = 0;

    private int velocityY = -20;// 跳跃加速度

    private double gameSpeed = 0;// 游戏速度
    private int frameCounter = 0;// 帧计数器

    private int catusX = 9999;// 带刺的树位置
    private boolean showCatus = false;

    public GamePanel() {// 导入贴图
        try {
            backGroundImage = ImageIO.read(new File("assets/dinosaur/background.png"));
            dinosaurJumpImage = ImageIO.read(new File("assets/dinosaur/dinosaur game player jump.png"));
            dinosaurRunImage = ImageIO.read(new File("assets/dinosaur/dinosaur game player run.png"));
            catusImage = ImageIO.read(new File("assets\\dinosaur\\cactus.png"));
            int frameWidth = 32;
            int frameHeight = 32;
            runFrames = new BufferedImage[3];
            jumpFrames = new BufferedImage[4];
            for (int i = 0; i < 4; i++) {
                if (i < 3)
                    runFrames[i] = dinosaurRunImage.getSubimage(frameWidth * i, 0, frameHeight, frameHeight);
                jumpFrames[i] = dinosaurJumpImage.getSubimage(frameWidth * i, 0, frameHeight, frameHeight);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {// 绘制贴图
        super.paintComponent(g);
        g.drawImage(backGroundImage, backGroundX, 0, getWidth(), getHeight(), this);
        g.drawImage(backGroundImage, backGroundX + 1260, 0, getWidth(), getHeight(), this);
        if (showCatus) {
            g.drawImage(catusImage, catusX, 450 + 16, 80, 80, this);
        }
        if (isJump)
            g.drawImage(jumpFrames[currentRunFrame], 96, playY, 96, 96, this);
        else
            g.drawImage(runFrames[currentRunFrame], 96, playY, 96, 96, this);
        /*
         * 背景(最下层)→仙人掌→恐龙(最上层)
         */

    }

    public void update() {
        repaint();
        randomCatus();
        if (backGroundX <= -1260)
            backGroundX = 0;
        backGroundX -= 10 * gameSpeed;
        if (showCatus) {
            catusX -= 10 * gameSpeed;
            if (catusX <= 0 - 96)
                showCatus = false;
        }
        if (playY - 450 >= -60 && Math.abs(catusX - 96) <= 60)// 碰撞到仙人掌
            gameSpeed = 0;

        if (isJump) {
            playY += velocityY * gameSpeed;
            velocityY += 2 * gameSpeed;

            currentJumpFrame+=(gameSpeed+0.9)/1;

            if (currentJumpFrame >= 4)
                currentJumpFrame = 0;
            if (playY >= 450) {
                playY = 450;
                isJump = false;
                velocityY = -20;//在这里更新确保不会二段跳跃
            }
        } else {
            if (frameCounter < 3/gameSpeed) {//每3帧改变贴图
                frameCounter++;
            }

            else {
                frameCounter = 0;
                currentRunFrame++;
            }

            if (currentRunFrame >= 3)
                currentRunFrame = 0;
        }
        try {
            Thread.sleep(10 * (long)gameSpeed);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void randomCatus() {//随机生成仙人掌
        Random random = new Random();
        if (!showCatus && random.nextInt(100) < 5) {// 每一帧百分之5
            showCatus = true;
            catusX = 1280 + random.nextInt(300); // 从屏幕右边 1280~1580 随机生成
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_SPACE) {
                isJump = true;
            if (gameSpeed == 0) {
                gameSpeed = 1;
                catusX = -96;
                showCatus = false;
                catusX = 9999;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

}
