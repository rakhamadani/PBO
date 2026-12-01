package Kuis2;

public abstract class Karakter  {
    public String nama;

    public Karakter(String nama) {
        this.nama = nama;
    }

    public abstract void hancurkan(DestroyAble da);
}
