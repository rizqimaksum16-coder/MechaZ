package serangan;

import karakter.Pemain;
import musuh.Musuh;

public class SeranganBiasa implements Serangan {
    @Override
    public String getNama() {
        return "Serang Biasa";
    }
    
    @Override
    public boolean bisaDipakai() {
        return true;
    }
    
    @Override
    public int pakai(Pemain pemain, Musuh musuh) {
        int damage = pemain.getKekuatanSerang();
        musuh.kenaDamage(damage);
        return damage;
    }
    
    @Override
    public void kurangiJeda() {
    }
}
