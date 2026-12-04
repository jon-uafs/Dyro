package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

public class PowerUpScreen extends Level {
    private static final int STEP_CHOOSE_UPGRADE = 0;
    private static final int STEP_CHOOSE_DIE = 1;
    private static final int STEP_DONE = 2;

    private int currentMenuStep = STEP_CHOOSE_UPGRADE;
    private int chosenUpgrade = 0;
    private String resultMessage = "";

    private Font titleFont = new Font("Arial", Font.BOLD, 30);
    private Font uiFont = new Font("Arial", Font.BOLD, 22);

    public PowerUpScreen(DiceHand hand, Sprites sprites) {
        super(hand, sprites);
        this.inCutscene = false;
    }

    @Override
    public void setupCutscene() {}

    @Override
    public void updateGameplay() {}

    @Override
    public void handleGameplayInput(int keyCode) {
        if (currentMenuStep == STEP_CHOOSE_UPGRADE) {
            if (keyCode == KeyEvent.VK_1 || keyCode == KeyEvent.VK_NUMPAD1) {
                chosenUpgrade = 1;
                currentMenuStep = STEP_CHOOSE_DIE;
            } else if (keyCode == KeyEvent.VK_2 || keyCode == KeyEvent.VK_NUMPAD2) {
                chosenUpgrade = 2;
                currentMenuStep = STEP_CHOOSE_DIE;
            }
        } 
        else if (currentMenuStep == STEP_CHOOSE_DIE) {
            int dieIndex = -1;
            if (keyCode == KeyEvent.VK_1 || keyCode == KeyEvent.VK_NUMPAD1) dieIndex = 0;
            else if (keyCode == KeyEvent.VK_2 || keyCode == KeyEvent.VK_NUMPAD2) dieIndex = 1;
            else if (keyCode == KeyEvent.VK_3 || keyCode == KeyEvent.VK_NUMPAD3) dieIndex = 2;

            if (dieIndex != -1) {
                Die oldDie = hand.getDie(dieIndex);

                if (chosenUpgrade == 1) {
                    hand.replaceDie(dieIndex, new LoadedDie(oldDie));
                    resultMessage = "Die " + (dieIndex + 1) + " is now a Loaded Die (rolls twice, keeps higher)!";
                } else if (chosenUpgrade == 2) {
                    hand.replaceDie(dieIndex, new FloorLockDie(oldDie, 3));
                    resultMessage = "Die " + (dieIndex + 1) + " now has Floor Lock (cannot roll below 3)!";
                }

                currentMenuStep = STEP_DONE;
            }
        } 
        else if (currentMenuStep == STEP_DONE) {
            if (keyCode == KeyEvent.VK_SPACE || keyCode == KeyEvent.VK_ENTER) {
                levelComplete = true;
            }
        }
    }

    @Override
    public void renderGameplay(Graphics g) {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(150, 120, 980, 320);
        g.setColor(Color.WHITE);
        g.drawRect(150, 120, 980, 320);

        g.setFont(titleFont);
        g.drawString("CHOOSE A DIE POWER-UP", 430, 180);

        g.setFont(uiFont);
        if (currentMenuStep == STEP_CHOOSE_UPGRADE) {
            g.drawString("Press [1] : Loaded Die (Advantage - rolls twice, keeps highest)", 200, 260);
            g.drawString("Press [2] : Floor Lock (Any roll below 3 becomes a 3)", 200, 320);
        } 
        else if (currentMenuStep == STEP_CHOOSE_DIE) {
            String upgradeName = (chosenUpgrade == 1) ? "Loaded Die" : "Floor Lock (Min 3)";
            g.drawString("Selected: " + upgradeName, 200, 250);
            g.drawString("Press [1], [2], or [3] to apply it to one of your dice.", 200, 310);
        } 
        else if (currentMenuStep == STEP_DONE) {
            g.drawString(resultMessage, 200, 260);
            g.drawString("Press [SPACE] or [ENTER] to head to MidTower!", 200, 330);
        }
        
        hand.render(g, sprites);
    }
}
