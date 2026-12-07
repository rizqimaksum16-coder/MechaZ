package musuh;

import karakter.Pemain;
import game.GameConstants;

public class RobotKomandan extends Musuh {
    public RobotKomandan() {
        super("Robot Komandan", GameConstants.ROBOT_KOMANDAN_HP, GameConstants.ROBOT_KOMANDAN_ATK);
    }
    
    @Override
    public boolean giliranKuat() {
        return (getGiliran() + 1) % GameConstants.ROBOT_KOMANDAN_BURST_INTERVAL == 0;
    }
    
    @Override
    public int serang(Pemain pemain) {
        if (giliranKuat()) {
            return hit(pemain, GameConstants.ROBOT_KOMANDAN_BURST_MULTIPLIER, "meluncurkan SALVO RUDAL");
        } else {
            return hit(pemain, 1.0, "menembakkan senapan plasma");
        }
    }
}
