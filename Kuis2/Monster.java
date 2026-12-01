package Kuis2;

public class Monster extends Karakter  {
    int tenaga;

    public Monster (String nama, int tenaga) {
        super(nama);
        this.tenaga = tenaga;

    }

    public void hancurkan(DestroyAble da) {
        System.out.println("Gedung telah dihancurkan! Oleh " + this.nama);
        
    }
}