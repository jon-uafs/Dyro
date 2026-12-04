package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class CutsceneStep {
    private String text;
    private BufferedImage characterImage;
    
    private Font textFont = new Font("Arial", Font.PLAIN, 20);

    public CutsceneStep(String text, String imagePath) {
        this.text = text;
        loadImage(imagePath);
    }

    private void loadImage(String path) {
        if (path == null) return;
        try {
            this.characterImage = ImageIO.read(new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void render(Graphics g) {
        if (characterImage != null) {
            g.drawImage(characterImage, 100, 250, null);
        }

        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(50, 520, 1180, 150);

        g.setColor(Color.WHITE);
        g.drawRect(50, 520, 1180, 150);
        
        g.setFont(textFont);
     
        g.drawString(text, 80, 600);
        g.drawString("[Press SPACE to continue]", 950, 650);
    }
}
