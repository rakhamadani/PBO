package Jobsheet12.Tugas;

public class WalkingZombie extends Zombie {
    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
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
}
