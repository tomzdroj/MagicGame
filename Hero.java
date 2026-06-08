public class Hero {
    private String name;
    private int health;
    private int exp;
    private int progress;



    public Hero(String name, int health, int exp, int progress) {
        this.name = name;
        this.health = health;
        this.exp = exp;
        this.progress = progress;
    }
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getExp() {
        return exp;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }
    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

}