package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.Random;

public class HighTower extends Level {
    private int bossHP = 65;
    private int playerHP = 50;

    private boolean playerTurn = true;
    private boolean bossDefeated = false;
    private boolean playerDefeated = false;
    private boolean battleStarted = false;
    private int angryFaceIndex = 0;
    
    private String[] battleQuotes = {
        "Welcome to the top of the stack. Prepare for a StackOverflowError!",
        "Careful with those object references. One wrong move and I'll leave your health bar pointing straight to null.",
        "You claim to implement Comparable, yet you aren't even in my league.",
        "I am the root of this hierarchy. Nobody overrides the HighTower!"
    };
    
    private int quoteIndex = 0;
    private String currentBossQuote = "";

    private Random r = new Random();
    private String statusMessage = "Final Battle! Press R to roll.";
    private Font uiFont = new Font("Arial", Font.BOLD, 22);
    private Font quoteFont = new Font("Arial", Font.ITALIC, 18);

    public HighTower(DiceHand hand, Sprites sprites) {
        super(hand, sprites);
        setupCutscene();
        shuffleQuotes();
    }

    @Override
    public void setupCutscene() {
        cutscene.add(new CutsceneStep("So, you climbed all the way to HighTower.", "images/Angry.png"));
        cutscene.add(new CutsceneStep("I won't hold back here. Show me what those upgraded dice can do!", "images/Yelling.png"));
    }

    private void shuffleQuotes() {
        for (int i = 0; i < battleQuotes.length; i++) {
            int j = r.nextInt(battleQuotes.length);
            String temp = battleQuotes[i];
            battleQuotes[i] = battleQuotes[j];
            battleQuotes[j] = temp;
        }
    }

    private String getNextQuote() {
        if (quoteIndex >= battleQuotes.length) {
            shuffleQuotes();
            quoteIndex = 0;
        }
        String quote = battleQuotes[quoteIndex];
        quoteIndex++;
        return quote;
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
    public void updateGameplay() {
        if (bossDefeated) {
            levelComplete = true;
            return;
        }

        if (!battleStarted) {
            sprites.currentExpression = sprites.angry_;
            battleStarted = true;
        }
    }

    @Override
    public void handleGameplayInput(int keyCode) {
        if (hand.isRolling()) return;

        if (playerDefeated) {
            if (keyCode == KeyEvent.VK_ENTER) {
                bossHP = 65;
                playerHP = 50;
                playerTurn = true;
                playerDefeated = false;
                currentBossQuote = "";
                quoteIndex = 0;
                shuffleQuotes();
                sprites.currentExpression = sprites.angry_;
                hand.hideRoll();
                statusMessage = "Final Battle! Press R to roll.";
            }
            return;
        }

     // Player's Turn
        if (playerTurn && keyCode == KeyEvent.VK_R) {
            int damage = hand.rollAll();
            bossHP -= damage;
            sprites.currentExpression = sprites.flinch_;

            if (bossHP <= 0) {
                bossHP = 0;
                bossDefeated = true;
                cutscene.clear();
                cutscene.add(new CutsceneStep(
                    "Fine, you pass the class. Now get out of my memory space before I garbage-collect you.","images/AngryPoint.png"
                ));
                currentStep = 0;
                inCutscene = true;
            } else {
                statusMessage = "You dealt " + damage + " damage! Press SPACE for the Hightwer's turn.";
                playerTurn = false;
            }
        }
        // Boss's Turn
        else if (!playerTurn && keyCode == KeyEvent.VK_SPACE) {
            currentBossQuote = getNextQuote();
            int attackRoll = r.nextInt(3);
            int bossDamage = 0;

            if (attackRoll == 0) {
                bossDamage = r.nextInt(6) + 7;
                setNextAngryFace();
                statusMessage = "Boss hit you for " + bossDamage + " damage! Press R to roll.";
            } else if (attackRoll == 1) {
                bossDamage = r.nextInt(5) + 13;
                sprites.currentExpression = sprites.yell_;
                statusMessage = "CRITICAL STRIKE! Hightower hit you for " + bossDamage + " damage! Press R to roll.";
            } else {
                bossDamage = 8;
                bossHP += 8;
                if (bossHP > 70) {
                    bossHP = 70;
                }
                sprites.currentExpression = sprites.angryPoint_;
                statusMessage = "SIPHON! Hightwer drained 8 HP and healed itself! Press R to roll.";
            }

            playerHP -= bossDamage;

            if (playerHP <= 0) {
                playerHP = 0;
                playerDefeated = true;
                statusMessage = "You were defeated! Press ENTER to retry HighTower.";
            } else {
                playerTurn = true;
            }
        }
    }

    @Override
    public void renderGameplay(Graphics g) {
        sprites.renderCharacter(g);

        g.setFont(uiFont);
        g.setColor(Color.WHITE);
        g.drawString("HighTower (FINAL BOSS) - Boss HP: " + bossHP, 50, 60);
        g.drawString("Player HP: " + playerHP, 50, 95);
        g.drawString(statusMessage, 50, 140);

        if (!currentBossQuote.equals("")) {
            g.setColor(new Color(0, 0, 0, 200));
            g.fillRect(40, 380, 1200, 60);
            g.setColor(Color.WHITE);
            g.drawRect(40, 380, 1200, 60);

            g.setFont(quoteFont);
            g.drawString("\"" + currentBossQuote + "\"", 60, 400);
            g.setFont(uiFont);
        }

        hand.render(g, sprites);
    }
}
