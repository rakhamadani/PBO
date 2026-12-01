package Jobsheet12.Tugas;

public class Tester {
    public static void main(String[] args) {
        WalkingZombie walkingZombie = new WalkingZombie(100, 1);
        JumpingZombie jumpingZombie = new JumpingZombie(100, 2);
        Barrier barrier = new Barrier(100);
        Plant plant = new Plant();

        System.out.println("Walking Zombie Data =");
        System.out.println(walkingZombie.getZombieInfo());
        System.out.println("Jumping Zombie Data =");
        System.out.println(jumpingZombie.getZombieInfo());
        System.out.println(barrier.getBarrierInfo());
        System.out.println("------------------------------------");

        for (int i = 0; i < 4; i++) {
            plant.doDestroy(walkingZombie);
            plant.doDestroy(jumpingZombie);
            plant.doDestroy(barrier);
        }

        System.out.println("Walking Zombie Data =");
        System.out.println(walkingZombie.getZombieInfo());
        System.out.println("Jumping Zombie Data =");
        System.out.println(jumpingZombie.getZombieInfo());
        System.out.println(barrier.getBarrierInfo());
    }
}
