package doragon;

import javax.swing.*;

public class GameMain {
    public static void main(String[] args) {
        JFrame gameFrame=new JFrame("doragon");
        gameFrame.setSize(1280, 720);
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel=new GamePanel();
        gameFrame.add(gamePanel);

        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true);




        while(true){
            gamePanel.update();

            try {
                Thread.sleep(16);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
