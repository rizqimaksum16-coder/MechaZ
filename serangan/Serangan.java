package serangan;

import karakter.Pemain;
import musuh.Musuh;

public interface Serangan {
    String getNama();
    boolean bisaDipakai();
    int pakai(Pemain pemain, Musuh musuh);
    void kurangiJeda();
}
