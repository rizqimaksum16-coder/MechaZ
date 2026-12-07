package musuh;

import karakter.Pemain;

public class KaijuSedang extends Musuh {
    public KaijuSedang(int nyawa, int kekuatanSerang) {
        super("KaijuSedang", nyawa, kekuatanSerang);
    }
    
    @Override
    public int serang(Pemain pemain) {
        return hit(pemain, 1.0, "menghantam dengan ekor besar");
    }
}
