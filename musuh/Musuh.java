package musuh;

import karakter.Karakter;
import karakter.Pemain;

public abstract class Musuh extends Karakter {
    private int giliran;
    private String aksi;
    
    public Musuh(String nama, int nyawa, int kekuatanSerang) {
        super(nama, nyawa, kekuatanSerang);
        this.giliran = 0;
        this.aksi = "";
    }
    
    public int getGiliran() { return giliran; }
    public String getAksi() { return aksi; }
    
    public abstract int serang(Pemain pemain);
    
    public boolean giliranKuat() {
        return false;
    }
    
    protected int hit(Pemain pemain, double multiplier, String aksiDeskripsi) {
        this.giliran++;
        this.aksi = aksiDeskripsi;
        int damage = (int) Math.floor(getKekuatanSerang() * multiplier);
        pemain.kenaDamage(damage);
        return damage;
    }
}
