package game;

public class Portal {
    private int maksimal;
    private int sisa;
    private boolean ditutup;
    
    public Portal(int maksimal) {
        this.maksimal = maksimal;
        this.sisa = maksimal;
        this.ditutup = false;
    }
    
    public int getMaksimal() { return maksimal; }
    public int getSisa() { return sisa; }
    public boolean isDitutup() { return ditutup; }
    
    public void kurangi() {
        if (sisa > 0) {
            sisa--;
        }
    }
    
    public void tutup() {
        this.ditutup = true;
        this.sisa = 0;
    }
}
