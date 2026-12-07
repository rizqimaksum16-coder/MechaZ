package musuh;

import karakter.Pemain;
import game.GameConstants;

public class KaijuKecil extends Musuh {
    public KaijuKecil() {
        super("Kaiju Kecil", GameConstants.KAIJU_KECIL_HP, GameConstants.KAIJU_KECIL_ATK);
    }
    
    @Override
    public int serang(Pemain pemain) {
        return hit(pemain, 1.0, "mencakar dengan ganas");
    }
}
