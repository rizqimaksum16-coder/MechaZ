package karakter;

public abstract class Karakter {
    private String nama;
    private int nyawa;
    private int nyawaMaksimal;
    private int kekuatanSerang;
    
    public Karakter(String nama, int nyawa, int kekuatanSerang) {
        this.nama = nama;
        this.nyawa = nyawa;
        this.nyawaMaksimal = nyawa;
        this.kekuatanSerang = kekuatanSerang;
    }
    
    public String getNama() { return nama; }
    public int getNyawa() { return nyawa; }
    public int getNyawaMaksimal() { return nyawaMaksimal; }
    public int getKekuatanSerang() { return kekuatanSerang; }
    
    public void setNyawa(int nyawa) {
        this.nyawa = Math.max(0, nyawa);
    }
    
    public void kenaDamage(int damage) {
        this.nyawa = Math.max(0, this.nyawa - damage);
    }
    
    public boolean masihHidup() {
        return this.nyawa > 0;
    }
}
