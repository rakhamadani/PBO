package Jobsheet12.Tugas;

public class JumpingZombie extends Zombie {
    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int percentage;
        switch (level) {
            case 1:
                percentage = 30;
                break;
            case 2:
                percentage = 40;
                break;
            case 3:
                percentage = 50;
                break;
            default:
                percentage = 0;
        }
        health += Math.round(health * percentage / 100.0f);
    }

    @Override
    public void destroyed() {
        health -= Math.round(health * 1 / 100.0f);
    }
}
