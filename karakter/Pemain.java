package karakter;

import serangan.Serangan;
import serangan.SeranganBiasa;
import serangan.TembakanLaser;
import game.GameConstants;
import java.util.ArrayList;
import java.util.List;

public class Pemain extends Karakter {
    private List<Serangan> daftarSerangan;
    
    public Pemain() {
        super("Mecha Z", GameConstants.PEMAIN_HP_AWAL, GameConstants.PEMAIN_ATK);
        daftarSerangan = new ArrayList<>();
        daftarSerangan.add(new SeranganBiasa());
        daftarSerangan.add(new TembakanLaser());
    }
    
    public List<Serangan> getDaftarSerangan() {
        return daftarSerangan;
    }
    
    public void pulihkan(int jumlah) {
        int nyawaBaru = Math.min(getNyawaMaksimal(), getNyawa() + jumlah);
        setNyawa(nyawaBaru);
    }
    
    public void kurangiSemuaJeda() {
        for (Serangan serangan : daftarSerangan) {
            serangan.kurangiJeda();
        }
    }
}
