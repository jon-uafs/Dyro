package game;

public class WildcardDie extends Die {
    private int mirrorIndex;
    private boolean rolledMirror = false;

    public WildcardDie(Die oldDie) {
        super(oldDie);

        if (this.currNumFaces < faces.length) {
            this.currNumFaces++;
        }
        this.mirrorIndex = this.currNumFaces - 1;
    }

    @Override
    public int roll() {
        int randomIndex = r.nextInt(currNumFaces);

        if (randomIndex == mirrorIndex) {
            rolledMirror = true;
            this.currentValue = 1;
        } else {
            rolledMirror = false;
            this.currentValue = faces[randomIndex];
        }

        this.isRolling = true;
        this.rollTimer = 60;
        return this.currentValue;
    }

    @Override
    public String getFacesText() {
        String text = "[ ";
        for (int i = 0; i < currNumFaces; i++) {
            if (i == mirrorIndex) {
                text += "*";
            } else {
                text += faces[i];
            }
            if (i < currNumFaces - 1) {
                text += ", ";
            }
        }
        text += " ]";
        return text;
    }

    @Override
    public String getPowerUpTag() {
        return " [Wildcard]";
    }
}
