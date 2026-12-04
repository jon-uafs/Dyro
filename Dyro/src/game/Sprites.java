package game;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Sprites {
    public BufferedImage angry_, angryPoint_, explain_, explain2_, explainPoint_, flinch_, happy_, wave_, yell_;
    public BufferedImage currentExpression;

    public BufferedImage[] diceFaces = new BufferedImage[20];

    final int CHAR_X = 650;
    final int CHAR_Y = 80;

    public Sprites() {
        loadImages();
        this.currentExpression = wave_;
    }

    public void loadImages() {
        try {
            angry_ = ImageIO.read(new File("images/Angry.png"));
            angryPoint_  = ImageIO.read(new File("images/AngryPoint.png"));
            happy_ = ImageIO.read(new File("images/Happy.png"));
            explain_  = ImageIO.read(new File("images/Explain.png"));
            explainPoint_  = ImageIO.read(new File("images/ExplainPoint.png"));
            explain2_  = ImageIO.read(new File("images/Explain2.png"));
            flinch_  = ImageIO.read(new File("images/Flinch.png"));
            yell_  = ImageIO.read(new File("images/Yelling.png"));
            wave_  = ImageIO.read(new File("images/Wave.png"));
            
            for (int i = 0; i < 20; i++) {
                diceFaces[i] = ImageIO.read(new File("images/Face" + (i + 1) + ".png"));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void renderCharacter(Graphics g) {
        g.drawImage(this.currentExpression, CHAR_X, CHAR_Y, null);
    }
}