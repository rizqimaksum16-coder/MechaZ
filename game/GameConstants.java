package game;

public class GameConstants {
    // Pemain stats
    public static final int PEMAIN_HP_AWAL = 100;
    public static final int PEMAIN_ATK = 15;
    
    // Portal
    public static final int PORTAL_AWAL = 3;
    
    // Healing
    public static final int HEAL_PER_VICTORY = 20;
    public static final int HEAL_AFTER_RAJA_KAIJU = 50;
    public static final int HEAL_JALAN_RAYA = 10;
    public static final int HEAL_TEROWONGAN = 30;
    
    // Laser
    public static final int LASER_DAMAGE_MULTIPLIER = 3;
    public static final int LASER_COOLDOWN = 3;
    
    // Musuh stats - KaijuKecil
    public static final int KAIJU_KECIL_HP = 40;
    public static final int KAIJU_KECIL_ATK = 6;
    
    // Musuh stats - KaijuSedang (Jalan Raya)
    public static final int KAIJU_SEDANG_MUDAH_HP = 60;
    public static final int KAIJU_SEDANG_MUDAH_ATK = 8;
    
    // Musuh stats - KaijuSedang (Terowongan)
    public static final int KAIJU_SEDANG_KUAT_HP = 80;
    public static final int KAIJU_SEDANG_KUAT_ATK = 11;
    
    // Musuh stats - RajaKaiju
    public static final int RAJA_KAIJU_HP = 110;
    public static final int RAJA_KAIJU_ATK = 10;
    public static final int RAJA_KAIJU_BURST_INTERVAL = 3;
    public static final double RAJA_KAIJU_BURST_MULTIPLIER = 3.0;
    
    // Musuh stats - RobotKomandan
    public static final int ROBOT_KOMANDAN_HP = 120;
    public static final int ROBOT_KOMANDAN_ATK = 11;
    public static final int ROBOT_KOMANDAN_BURST_INTERVAL = 2;
    public static final double ROBOT_KOMANDAN_BURST_MULTIPLIER = 1.5;
}
