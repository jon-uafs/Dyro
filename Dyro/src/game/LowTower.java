package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.Random;

public class LowTower extends Level {
    private int bossHP = 45;
    private int playerHP = 30;
    private boolean playerTurn = true;
    private boolean playerDefeated = false;
    private boolean battleStarted = false;
    private int angryFaceIndex = 0;

    private Random r = new Random();
    private String statusMessage = "Your turn! Press R to roll.";
    private Font uiFont = new Font("Arial", Font.BOLD, 22);

    public LowTower(DiceHand hand, Sprites sprites) {
        super(hand, sprites);
        setupCutscene();
    }

    @Override
    public void setupCutscene() {
        cutscene.add(new CutsceneStep("Welcome to LowTower. This time, I fight back!", "images/Angry.png"));
    }

    @Override
    public void updateGameplay() {
        if (!battleStarted) {
            sprites.currentExpression = sprites.angry_;
            battleStarted = true;
        }
    }

    private void setNextAngryFace() {
        angryFaceIndex = (angryFaceIndex + 1) % 3;
        if (angryFaceIndex == 0) {
            sprites.currentExpression = sprites.angry_;
        } else if (angryFaceIndex == 1) {
            sprites.currentExpression = sprites.angryPoint_;
        } else {
            sprites.currentExpression = sprites.yell_;
        }
    }

    @Override
    public void handleGameplayInput(int keyCode) {
        if (hand.isRolling()) return;

        if (playerDefeated) {
            if (keyCode == KeyEvent.VK_ENTER) {
                bossHP = 45;
                playerHP = 30;
                playerTurn = true;
                playerDefeated = false;
                sprites.currentExpression = sprites.angry_;
                hand.hideRoll();
                statusMessage = "Your turn! Press R to roll.";
            }
            return;
        }

        if (playerTurn && keyCode == KeyEvent.VK_R) {
            int damage = hand.rollAll();
            bossHP -= damage;
            sprites.currentExpression = sprites.flinch_;

            if (bossHP <= 0) {
                bossHP = 0;
                levelComplete = true;
            } else {
                statusMessage = "You dealt " + damage + " damage! Press SPACE for Hightower's turn.";
                playerTurn = false;
            }
        }
        else if (!playerTurn && keyCode == KeyEvent.VK_SPACE) {
            int bossDamage = r.nextInt(6) + 3;
            playerHP -= bossDamage;
            setNextAngryFace();

            if (playerHP <= 0) {
                playerHP = 0;
                playerDefeated = true;
                statusMessage = "You were defeated! Press ENTER to retry LowTower.";
            } else {
                statusMessage = "Hightower hit you for " + bossDamage + " damage! Press R to roll.";
                playerTurn = true;
            }
        }
    }

    @Override
    public void renderGameplay(Graphics g) {
        sprites.renderCharacter(g);

        g.setFont(uiFont);
        g.setColor(Color.WHITE);
        g.drawString("LowTower - Hightower's HP: " + bossHP, 50, 60);
        g.drawString("Player HP: " + playerHP, 50, 95);
        g.drawString(statusMessage, 50, 140);

        hand.render(g, sprites);
    }
}