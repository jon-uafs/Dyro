package game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Game extends JPanel implements Runnable, KeyListener{
	private static final long serialVersionUID = -4247200390938731629L;
	public JFrame window;
	public Dimension dim;
	public boolean running;
	public Thread gameLoop;
	public static final int STATE_TITLE = 0;
    public static final int STATE_CUTSCENE = 1;
    public static final int STATE_PLAYING = 2;
    private int gameState = STATE_TITLE;
    private ArrayList<CutsceneStep> cutscene = new ArrayList<>();
    private int currentStep = 0;
    Font uiFont = new Font("Arial", Font.BOLD, 24);
	Background bg = new Background();
	Sprites sprites = new Sprites();
	DiceHand hand = new DiceHand();
	ArrayList<Level> levels = new ArrayList<>();
    int currentLevelIndex = 0;
    boolean gameWon = false;
	
	public Game(String title, int width, int height) {
		this.window = new JFrame(title);
		this.dim = new Dimension(width,height);
		this.window.setPreferredSize(this.dim);
		this.window.setMinimumSize(dim);
		this.window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.window.setLocationRelativeTo(null);
		this.window.setResizable(false);
		this.setDoubleBuffered(true);
		this.setPreferredSize(dim);
		this.window.add(this);
		this.setBackground(Color.black);
		this.setFocusable(true);
		this.addKeyListener(this);
		levels.add(new Intro(hand, sprites));
		levels.add(new UpgradeScreen(hand, sprites));
        levels.add(new LowTower(hand, sprites));
        levels.add(new PowerUpScreen(hand, sprites));
        levels.add(new MidTower(hand, sprites));
        levels.add(new FinalPowerUpScreen(hand, sprites));
		levels.add(new HighTower(hand, sprites));
	    setupCutscene();
	    this.window.setVisible(true);
	    this.requestFocusInWindow();
		this.start();
	}
	
	public void setupCutscene() {
		String welcome = "Welcome to Dyro! Let me show you how this works.";
		String explain = "Roll your dice to outscore your opponent.";
		
        cutscene.add(new CutsceneStep(welcome, "images/Wave.png"));
        cutscene.add(new CutsceneStep(explain, "images/Explain.png"));
    }
	
	public void update() {
	    if (gameState != STATE_PLAYING || gameWon) return;

	    Level currentLevel = levels.get(currentLevelIndex);
	    currentLevel.update();

	    if (currentLevel.isComplete()) {
	        hand.hideRoll();
	        currentLevelIndex++;

	        if (currentLevelIndex >= levels.size()) {
	            gameWon = true;
	        }
	    }
	}
	
	public void render(Graphics g) {
	    bg.render(g);

	    g.setFont(uiFont);
	    g.setColor(Color.WHITE);

	    if (gameState == STATE_TITLE) {
	        g.drawString("DYRO", 580, 300);
	        g.drawString("Press ENTER to Start", 500, 360);
	    } 
	    else if (gameState == STATE_CUTSCENE) {
	        CutsceneStep step = cutscene.get(currentStep);
	        step.render(g);
	    } 
	    else if (gameState == STATE_PLAYING) {
	        if (gameWon) {
	            g.drawString("YOU BEAT THE GAME!", 500, 350);
	        } else {
	            levels.get(currentLevelIndex).render(g);
	        }
	    }
	}
	
	@Override
	public void keyPressed(KeyEvent e) {
	    int key = e.getKeyCode();

	    if (gameState == STATE_TITLE && key == KeyEvent.VK_ENTER) {
	        gameState = STATE_CUTSCENE;
	    }
	    else if (gameState == STATE_CUTSCENE && key == KeyEvent.VK_SPACE) {
	        currentStep++;
	        if (currentStep >= cutscene.size()) {
	            gameState = STATE_PLAYING;
	        }
	    }
	    else if (gameState == STATE_PLAYING && !gameWon) {
	        levels.get(currentLevelIndex).handleKeyPress(key);
	    }
	}
    
	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyReleased(KeyEvent e) {}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		this.render(g);
		g.dispose();
		Toolkit.getDefaultToolkit().sync();
	}
	
	@Override
	public void run() {
		while(running) {
			update();
			repaint();
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	public void start() {
		this.running=true;
		this.gameLoop =  new Thread(this);
		this.gameLoop.start();
	}
	
	public static void main(String[] args) {
		Game game = new Game("Dyro",1280,720);
	}
}
