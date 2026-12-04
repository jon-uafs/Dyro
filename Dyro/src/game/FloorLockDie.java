package game;

public class FloorLockDie extends Die {
    private int minThreshold;

    public FloorLockDie(Die oldDie, int minThreshold) {
        super(oldDie);
        this.minThreshold = minThreshold;
    }

    @Override
    public int roll() {
        int result = super.roll();

        if (result < minThreshold) {
            this.currentValue = minThreshold;
        }

        return this.currentValue;
    }

    @Override
    public String getPowerUpTag() {
        return " [Min " + minThreshold + "]";
    }
}
