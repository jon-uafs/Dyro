package game;

import java.awt.Graphics;

public abstract class Level {
    protected Game game;
    protected boolean levelComplete = false;

    public Level(Game game) {
        this.game = game;
    }

    public abstract void init();
    public abstract void update();
    public abstract void render(Graphics g);

    public boolean isComplete() {
        return levelComplete;
    }
}
