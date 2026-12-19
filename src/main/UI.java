package main;

import object.OBJ_Key;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

public class UI {

    GamePanel gp;
    Font Palatino_Linotype_40, Palatino_Linotype_50;
    BufferedImage keyImage;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;

    double playTime;
    DecimalFormat dFormat = new DecimalFormat( "#0.00");

    public UI(GamePanel gp) {
        this.gp = gp;

        Palatino_Linotype_40 = new Font("Palatino Linotype", Font.BOLD, 20);
        Palatino_Linotype_50 = new Font("Palatino Linotype", Font.BOLD, 50);
        OBJ_Key key = new OBJ_Key(gp);
        keyImage = key.image;
    }

    public void showMessage(String text) {
        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2) {

        if(gameFinished == true) {

            g2.setFont(Palatino_Linotype_40);
            g2.setColor(new Color(232, 200, 120));

            String text;
            int textLenght;
            int x;
            int y;

            text = "You found the treasure!";
            textLenght = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenWidth/2 - textLenght/2;
            y = gp.screenHeight/2 - (gp.tileSize*3);
            g2.drawString(text, x, y);

            text = "Your Time is: " + dFormat.format(playTime) + "!";
            textLenght = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenWidth/2 - textLenght/2;
            y = gp.screenHeight/2 + (gp.tileSize*4);
            g2.drawString(text, x, y);

            g2.setFont(Palatino_Linotype_50);
            g2.setColor(new Color(232, 200, 120));
            text = "Congratulations! ";
            textLenght = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gp.screenWidth/2 - textLenght/2;
            y = gp.screenHeight/2 + (gp.tileSize*2);
            g2.drawString(text, x, y);

            gp.gameThread = null;

        }
        else {
            g2.setFont(Palatino_Linotype_40);
            g2.setColor(new Color(232, 200, 120));
            g2.drawImage(keyImage, gp.tileSize/5, gp.tileSize/5, gp.tileSize, gp.tileSize, null);
            g2.drawString("x = " + gp.player.hasKey, 20, 70);

            // TIME
            playTime += (double)1/60;
            g2.drawString("Time: " + dFormat.format(playTime), gp.tileSize*11, 65);

            // MESSAGE
            if (messageOn == true) {
                g2.setFont(g2.getFont().deriveFont(15F));
                g2.drawString(message, gp.tileSize/2, gp.tileSize*5);

                messageCounter++;

                if(messageCounter > 120) {
                    messageCounter = 0;
                    messageOn = false;
                }
            }

        }


    }
}
