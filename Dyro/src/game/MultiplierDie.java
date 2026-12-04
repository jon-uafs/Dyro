package game;

public class MultiplierDie extends Die {

    public MultiplierDie(Die oldDie) {
        super(oldDie);
    }

    @Override
    public int roll() {
        super.roll();
        
        int maxFace = faces[0];
        for (int i = 1; i < currNumFaces; i++) {
            if (faces[i] > maxFace) {
                maxFace = faces[i];
            }
        }
        
        if (this.currentValue == maxFace) {
            return this.currentValue * 2;
        } else {
            return this.currentValue;
        }
    }

    @Override
    public String getPowerUpTag() {
        return " [Crit x2]";
    }
}