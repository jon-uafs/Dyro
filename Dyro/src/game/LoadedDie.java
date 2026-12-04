package game;

public class LoadedDie extends Die {

    public LoadedDie(Die oldDie) {
        super(oldDie);
    }

    @Override
    public int roll() {
        int roll1 = faces[r.nextInt(currNumFaces)];
        int roll2 = faces[r.nextInt(currNumFaces)];

        this.currentValue = Math.max(roll1, roll2);

        this.isRolling = true;
        this.rollTimer = 60;

        return this.currentValue;
    }

    @Override
    public String getPowerUpTag() {
        return " [Loaded]";
    }
}
