package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

public class Intro extends Level {
    private int bossHP = 30;
    private int rollCount = 0;
    private String statusMessage = "Press R to roll your dice!";
    private Font uiFont = new Font("Arial", Font.BOLD, 22);

    public Intro(DiceHand hand, Sprites sprites) {
        super(hand, sprites);
        setupCutscene();
    }

    @Override
    public void setupCutscene() {
        cutscene.add(new CutsceneStep("Let's practice rolling your dice.", "images/Happy.png"));
        cutscene.add(new CutsceneStep("Press R to roll your dice and drop my HP to zero.", "images/Explain.png"));
    }

    @Override
    public void handleGameplayInput(int keyCode) {
        if (keyCode == KeyEvent.VK_R) {
            int damage = hand.rollAll();
            bossHP -= damage;
            rollCount++;
            statusMessage = "You rolled " + damage + " damage!";
            sprites.currentExpression = sprites.flinch_;

            if (bossHP <= 0) {
                bossHP = 0;
                levelComplete = true;
            } else if (rollCount == 1) {
                startDialogue("Nice roll! You dealt " + damage + " damage. Notice your dice sprites appeared!", "images/Explain.png");
            } else if (rollCount == 2) {
                startDialogue("As you fight through the game's towers, I will hit back, so keep upgrading your dice!", "images/ExplainPoint.png");
            } else if (rollCount == 3) {
                startDialogue("Finish me off to enter LowTower!", "images/AngryPoint.png");
            }
        }
    }
    
    
    public void startDialogue(String text, String imagePath) {
        cutscene.clear();
        cutscene.add(new CutsceneStep(text, imagePath));
        currentStep = 0;
        inCutscene = true;
    }
    
    @Override
    public void renderGameplay(Graphics g) {
        sprites.renderCharacter(g);

        g.setFont(uiFont);
        g.setColor(Color.WHITE);
        g.drawString("Tutorial - Hightower's HP: " + bossHP, 50, 60);
        g.drawString(statusMessage, 50, 100);
        if (rollCount >= 1) {
        	g.drawString("Press R to roll your dice!", 50, 150);
        } 

        hand.render(g, sprites);
    }

	@Override
	public void updateGameplay() {
		
	}
}