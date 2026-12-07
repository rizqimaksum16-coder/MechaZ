package game;

import musuh.Musuh;
import java.util.ArrayList;
import java.util.List;

public class Lokasi {
    private String nama;
    private String tema;
    private String deskripsi;
    private Musuh musuh;
    private int pulih;
    private List<Lokasi> lokasiBerikutnya;
    
    public Lokasi(String nama, String tema, String deskripsi, Musuh musuh, int pulih) {
        this.nama = nama;
        this.tema = tema;
        this.deskripsi = deskripsi;
        this.musuh = musuh;
        this.pulih = pulih;
        this.lokasiBerikutnya = new ArrayList<>();
    }
    
    public String getNama() { return nama; }
    public String getTema() { return tema; }
    public String getDeskripsi() { return deskripsi; }
    public Musuh getMusuh() { return musuh; }
    public int getPulih() { return pulih; }
    public List<Lokasi> getLokasiBerikutnya() { return lokasiBerikutnya; }
    
    public void tambahLokasiBerikutnya(Lokasi lokasi) {
        lokasiBerikutnya.add(lokasi);
    }
}
