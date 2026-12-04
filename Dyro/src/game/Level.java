package game;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public abstract class Level {
    protected DiceHand hand;
    protected Sprites sprites;

    protected ArrayList<CutsceneStep> cutscene = new ArrayList<>();
    protected int currentStep = 0;

    protected boolean inCutscene = true;
    protected boolean levelComplete = false;

    public Level(DiceHand hand, Sprites sprites) {
        this.hand = hand;
        this.sprites = sprites;
    }

    public void update() {
        if (!inCutscene) {
            hand.update();
            updateGameplay();
        }
    }

    public void render(Graphics g) {
        if (inCutscene && currentStep < cutscene.size()) {
            cutscene.get(currentStep).render(g);
        } else {
            renderGameplay(g);
        }
    }

    public void handleKeyPress(int keyCode) {
        if (inCutscene && currentStep < cutscene.size()) {
            if (keyCode == KeyEvent.VK_SPACE || keyCode == KeyEvent.VK_ENTER) {
                currentStep++;
                if (currentStep >= cutscene.size()) {
                    inCutscene = false;
                }
            }
        } else {
            inCutscene = false;
            handleGameplayInput(keyCode);
        }
    }
    

    public boolean isComplete() {
        return levelComplete;
    }

    public abstract void setupCutscene();
    public abstract void updateGameplay();
    public abstract void renderGameplay(Graphics g);
    public abstract void handleGameplayInput(int keyCode);
}
