package game;

import java.awt.Graphics;

public class DiceHand {
    private Die[] dice = new Die[3];
    private boolean showingRoll = false;
    private int lastTotal = 0;

    public DiceHand() {
        dice[0] = new Die(300, 450);
        dice[1] = new Die(500, 450);
        dice[2] = new Die(700, 450);
    }

    public int rollAll() {
        int total = 0;
        for (int i = 0; i < dice.length; i++) {
            total += dice[i].roll();
        }
        this.lastTotal = total;
        this.showingRoll = true;
        return total;
    }

    public void hideRoll() {
        this.showingRoll = false;
    }

    public Die getDie(int index) {
        if (index >= 0 && index < dice.length) {
            return dice[index];
        }
        return null;
    }

    public void replaceDie(int index, Die upgradedDie) {
        if (index >= 0 && index < dice.length) {
            dice[index] = upgradedDie;
        }
    }

    public int getLastTotal() {
        return lastTotal;
    }

    public boolean isShowingRoll() {
        return showingRoll;
    }

    public void render(Graphics g, Sprites sprites) {
    	int startX = 40;
    	int columnSpacing = 420;
    	int bottomY = 650;

    	for (int i = 0; i < dice.length; i++) {
    	    dice[i].renderFacesText(g, "Die " + (i + 1), startX + (i * columnSpacing), bottomY);
    	}

    	if (showingRoll) {
    	    for (int i = 0; i < dice.length; i++) {
    	        dice[i].renderSprite(g, sprites);
    	    }
    	    if (!isRolling()) {
    	        g.drawString("Roll Total: " + lastTotal, 300, 600);
    	    }
    	}
    }
    
    public void update() {
        for (int i = 0; i < dice.length; i++) {
            dice[i].update();
        }
    }

    public boolean isRolling() {
        for (int i = 0; i < dice.length; i++) {
            if (dice[i].isRolling()) {
                return true;
            }
        }
        return false;
    }
}
