package Jobsheet12.Tugas;

public class Zombie implements Destroyable {
    protected int health;
    protected int level;

    public Zombie(int health, int level) {
        this.health = health;
        this.level = level;
    }

    public void heal() {
        int percentage;
        switch (level) {
            case 1:
                percentage = 10;
                break;
            case 2:
                percentage = 30;
                break;
            case 3:
                percentage = 40;
                break;
            default:
                percentage = 0;
        }
        health += Math.round(health * percentage / 100.0f);
    }

    @Override
    public void destroyed() {
        health -= Math.round(health * 2 / 100.0f);
    }

    public String getZombieInfo() {
        return "Health = " + health + "\nLevel = " + level + "\n";
    }
}
