package Kuis2;

public class Robot extends Karakter {
    int armor;

    public Robot(String nama, int armor) {
        super(nama);
        this.armor = armor;
    }

    public void hancurkan(DestroyAble da) {
        System.out.println("Objek telah dihancurkan! Oleh " + this.nama);
        
    }

    
}
