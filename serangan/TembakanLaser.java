package serangan;

import karakter.Pemain;
import musuh.Musuh;
import game.GameConstants;

public class TembakanLaser implements Serangan {
    private int jeda;
    
    public TembakanLaser() {
        this.jeda = 0;
    }
    
    @Override
    public String getNama() {
        if (jeda > 0) {
            return "Tembakan Laser (siap dalam " + jeda + " giliran)";
        } else {
            return "Tembakan Laser (siap!)";
        }
    }
    
    @Override
    public boolean bisaDipakai() {
        return jeda == 0;
    }
    
    @Override
    public int pakai(Pemain pemain, Musuh musuh) {
        int damage = pemain.getKekuatanSerang() * GameConstants.LASER_DAMAGE_MULTIPLIER;
        musuh.kenaDamage(damage);
        this.jeda = GameConstants.LASER_COOLDOWN;
        return damage;
    }
    
    @Override
    public void kurangiJeda() {
        if (jeda > 0) {
            jeda--;
        }
    }
    
    public int getJeda() {
        return jeda;
    }
}
