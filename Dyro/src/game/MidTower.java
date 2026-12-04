package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.Random;

public class MidTower extends Level {
    private int bossHP = 60;
    private int playerHP = 40;
    private int bossTurnCount = 0;

    private boolean playerTurn = true;
    private boolean playerDefeated = false;
    private boolean battleStarted = false;
    private int angryFaceIndex = 0;
    
    private String[] battleQuotes = {
    	    "I hope you brought a try-catch block, because you're about to throw a fatal exception.",
    	    "You think you can beat me? Please. You extend my base class! Everything you know, you inherited from me!",
    	    "I'm declaring my defenses final. Good luck overriding this!",
    	    "Stop trying to instantiate an abstract victory. You don't even have a concrete plan."
    	};
    
	private int quoteIndex = 0;
	private String currentBossQuote = "";
	private Font quoteFont = new Font("Arial", Font.ITALIC, 18);

    private Random r = new Random();
    private String statusMessage = "Your turn! Press R to roll.";
    private Font uiFont = new Font("Arial", Font.BOLD, 22);

    public MidTower(DiceHand hand, Sprites sprites) {
        super(hand, sprites);
        setupCutscene();
        shuffleQuotes();
    }

    @Override
    public void setupCutscene() {
        cutscene.add(new CutsceneStep("Impressive... you made it past LowTower.", "images/Angry.png"));
        cutscene.add(new CutsceneStep("In MidTower, I hit harder, and every 3rd turn I unleash a Heavy Attack!", "images/AngryPoint.png"));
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

    @Override
    public void handleGameplayInput(int keyCode) {
        if (hand.isRolling()) return;

        if (playerDefeated) {
            if (keyCode == KeyEvent.VK_ENTER) {
            	currentBossQuote = "";
            	quoteIndex = 0;
            	shuffleQuotes();
                bossHP = 60;
                playerHP = 40;
                bossTurnCount = 0;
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
            bossTurnCount++;
            int bossDamage;
            currentBossQuote = getNextQuote();

            if (bossTurnCount % 3 == 0) {
                bossDamage = r.nextInt(5) + 10;
                sprites.currentExpression = sprites.yell_;
                statusMessage = "HEAVY ATTACK! Hightower hit you for " + bossDamage + " damage! Press R to roll.";
            } else {
                bossDamage = r.nextInt(6) + 5;
                setNextAngryFace();
                statusMessage = "Hightower hit you for " + bossDamage + " damage! Press R to roll.";
            }

            playerHP -= bossDamage;

            if (playerHP <= 0) {
                playerHP = 0;
                playerDefeated = true;
                statusMessage = "You were defeated! Press ENTER to retry MidTower.";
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
        g.drawString("MidTower - Hightower's HP: " + bossHP, 50, 60);
        g.drawString("Player HP: " + playerHP, 50, 95);
        g.drawString(statusMessage, 50, 140);

        if (!playerDefeated && bossTurnCount % 3 == 2) {
            g.setColor(Color.RED);
            g.drawString("WARNING: Hightower is charging a Heavy Attack!", 50, 180);
            g.setColor(Color.WHITE);
        }
        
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
