package musuh;

import karakter.Pemain;
import game.GameConstants;

public class RajaKaiju extends Musuh {
    public RajaKaiju() {
        super("Raja Kaiju", GameConstants.RAJA_KAIJU_HP, GameConstants.RAJA_KAIJU_ATK);
    }
    
    @Override
    public boolean giliranKuat() {
        return (getGiliran() + 1) % GameConstants.RAJA_KAIJU_BURST_INTERVAL == 0;
    }
    
    @Override
    public int serang(Pemain pemain) {
        if (giliranKuat()) {
            return hit(pemain, GameConstants.RAJA_KAIJU_BURST_MULTIPLIER, "melepaskan NAPAS API DAHSYAT");
        } else {
            return hit(pemain, 1.0, "menerjang dengan tanduk");
        }
    }
}
