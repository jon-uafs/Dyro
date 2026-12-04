package game;

import java.awt.Graphics;
import java.util.Random;

public class Die {
    protected int[] faces = new int[20];
    protected int currNumFaces = 6;
    protected int currentValue = 1;
    protected int displayValue = 1;
    protected int spriteX, spriteY;
    protected Random r = new Random();

    protected boolean isRolling = false;
    protected int rollTimer = 0;

    public Die(int spriteX, int spriteY) {
        this.spriteX = spriteX;
        this.spriteY = spriteY;
        for (int i = 0; i < faces.length; i++) {
            faces[i] = i + 1;
        }
    }
    
    public Die(Die oldDie) {
        this.spriteX = oldDie.spriteX;
        this.spriteY = oldDie.spriteY;
        this.currNumFaces = oldDie.currNumFaces;
        this.currentValue = oldDie.currentValue;
        this.displayValue = oldDie.displayValue;

        for (int i = 0; i < oldDie.faces.length; i++) {
            this.faces[i] = oldDie.faces[i];
        }
    }

    public String getPowerUpTag() {
        return "";
    }

    public int roll() {
        int randomIndex = r.nextInt(currNumFaces);
        this.currentValue = faces[randomIndex];

        this.isRolling = true;
        this.rollTimer = 60;

        return this.currentValue;
    }

    public void update() {
        if (!isRolling) return;

        rollTimer--;

        if (rollTimer % 5 == 0) {
            int randomIndex = r.nextInt(currNumFaces);
            this.displayValue = faces[randomIndex];
        }

        if (rollTimer <= 0) {
            isRolling = false;
            displayValue = currentValue;
        }
    }

    public boolean isRolling() {
        return isRolling;
    }

    public String getFacesText() {
        String text = "[ ";
        for (int i = 0; i < currNumFaces; i++) {
            text += faces[i];
            if (i < currNumFaces - 1) {
                text += ", ";
            }
        }
        text += " ]";
        return text;
    }

    public void renderFacesText(Graphics g, String label, int textX, int textY) {
    	g.drawString(label + getPowerUpTag() + ": " + getFacesText(), textX, textY);
    }

    public void renderSprite(Graphics g, Sprites sprites) {
        if (displayValue >= 1 && displayValue <= sprites.diceFaces.length) {
            g.drawImage(sprites.diceFaces[displayValue - 1], spriteX, spriteY, null);
        }
    }
    
    public void addFaces(int amount) {
        currNumFaces += amount;
        if (currNumFaces > faces.length) {
            currNumFaces = faces.length;
        }
    }

    public void upgradeLowestFace(int amount) {
        int lowestIndex = 0;
        for (int i = 1; i < currNumFaces; i++) {
            if (faces[i] < faces[lowestIndex]) {
                lowestIndex = i;
            }
        }

        faces[lowestIndex] += amount;
        if (faces[lowestIndex] > 20) {
            faces[lowestIndex] = 20;
        }
    }
}