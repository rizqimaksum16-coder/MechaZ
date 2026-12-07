package game;

import karakter.Pemain;
import musuh.*;
import serangan.Serangan;
import ui.UI;
import java.util.Scanner;

public class Permainan {
    private Pemain pemain;
    private Portal portal;
    private Lokasi lokasiAwal;
    private Lokasi lokasiSekarang;
    private Scanner scanner;
    private boolean gameOver;
    
    public Permainan() {
        this.scanner = new Scanner(System.in);
        this.gameOver = false;
        
        // Shutdown hook untuk auto-close scanner
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (scanner != null) {
                scanner.close();
            }
        }));
    }
    
    public void mulai() {
        pemain = new Pemain();
        portal = new Portal(GameConstants.PORTAL_AWAL);
        lokasiAwal = buatPeta();
        lokasiSekarang = lokasiAwal;
        gameOver = false;
        
        UI.showTitle();
        System.out.println("     [Enter] Mulai Misi");
        InputHelper.waitForEnter(scanner);
        
        masukLokasi(lokasiAwal.getLokasiBerikutnya().get(0));
    }
    
    private Lokasi buatPeta() {
        Lokasi pangkalan = new Lokasi("Pangkalan", "base", 
            "Markas terakhir umat manusia. Mechamu siap diluncurkan!", null, 0);
        
        Lokasi kotaHancur = new Lokasi("Kota Hancur", "city", 
            "Reruntuhan kota. Seekor Kaiju Kecil muncul!\nTutorial: Laser = damage " + 
            GameConstants.LASER_DAMAGE_MULTIPLIER + "×, tapi ada cooldown " + 
            (GameConstants.LASER_COOLDOWN - 1) + " giliran.", 
            new KaijuKecil(), 0);
        
        Lokasi persimpangan = new Lokasi("Persimpangan", "cross", 
            "Jalan bercabang. Pilih rutemu!", null, 0);
        
        Lokasi jalanRaya = new Lokasi("Jalan Raya", "road", 
            "Jalan terbuka, Kaiju lebih mudah. Mecha diperbaiki sedikit (+" + 
            GameConstants.HEAL_JALAN_RAYA + " HP).", 
            new KaijuSedang(GameConstants.KAIJU_SEDANG_MUDAH_HP, GameConstants.KAIJU_SEDANG_MUDAH_ATK), 
            GameConstants.HEAL_JALAN_RAYA);
        
        Lokasi terowongan = new Lokasi("Terowongan", "tunnel", 
            "Gelap dan sempit, Kaiju lebih kuat. Stasiun darurat memulihkan +" + 
            GameConstants.HEAL_TEROWONGAN + " HP.", 
            new KaijuSedang(GameConstants.KAIJU_SEDANG_KUAT_HP, GameConstants.KAIJU_SEDANG_KUAT_ATK), 
            GameConstants.HEAL_TEROWONGAN);
        
        Lokasi gerbangPortal = new Lokasi("Gerbang Portal", "gate", 
            "Portal raksasa berpendar. Raja Kaiju menjaganya!", 
            new RajaKaiju(), 0);
        
        pangkalan.tambahLokasiBerikutnya(kotaHancur);
        kotaHancur.tambahLokasiBerikutnya(persimpangan);
        persimpangan.tambahLokasiBerikutnya(jalanRaya);
        persimpangan.tambahLokasiBerikutnya(terowongan);
        jalanRaya.tambahLokasiBerikutnya(gerbangPortal);
        terowongan.tambahLokasiBerikutnya(gerbangPortal);
        
        return pangkalan;
    }
    
    private void masukLokasi(Lokasi lokasi) {
        if (gameOver) return;
        
        lokasiSekarang = lokasi;
        UI.clear();
        UI.showLokasi(lokasi.getNama(), lokasi.getDeskripsi());
        
        if (lokasi.getPulih() > 0) {
            pemain.pulihkan(lokasi.getPulih());
            UI.showLog("Nyawa pulih +" + lokasi.getPulih() + " HP!", "heal");
            UI.pause(1500);
        }
        
        if (lokasi.getMusuh() != null) {
            battle(lokasi.getMusuh());
        } else {
            lanjut();
        }
    }
    
    private void battle(Musuh musuh) {
        while (pemain.masihHidup() && musuh.masihHidup() && !gameOver) {
            UI.showBattle(pemain, musuh, lokasiSekarang.getNama(), portal);
            UI.showMenuSerangan(pemain);
            
            // Input validation - pilihan serangan
            int pilihan = InputHelper.readInt(scanner, 0, pemain.getDaftarSerangan().size());
            
            if (pilihan == -1) {
                UI.clear();
                UI.showBattle(pemain, musuh, lokasiSekarang.getNama(), portal);
                System.out.println();
                UI.showLog("Input tidak valid! Masukkan angka 0-" + pemain.getDaftarSerangan().size() + ".", "warning");
                UI.pause(1500);
                continue;
            }
            
            // Konfirmasi keluar pertempuran
            if (pilihan == 0) {
                UI.clear();
                UI.showBattle(pemain, musuh, lokasiSekarang.getNama(), portal);
                System.out.println();
                System.out.print(UI.getMargin() + "⚠ Yakin ingin kabur dari pertempuran? Dunia akan hancur! (Y/N) >> ");
                
                if (InputHelper.readConfirmation(scanner)) {
                    gameOver = true;
                    endingKalah("Kamu kabur dari pertempuran. Dunia hancur.");
                    return;
                } else {
                    UI.showLog("Batal keluar. Lanjutkan bertarung!", "info");
                    UI.pause(1000);
                    continue;
                }
            }
            
            Serangan serangan = pemain.getDaftarSerangan().get(pilihan - 1);
            
            // Validasi cooldown laser
            if (!serangan.bisaDipakai()) {
                UI.clear();
                UI.showBattle(pemain, musuh, lokasiSekarang.getNama(), portal);
                System.out.println();
                UI.showLog("Laser belum siap! Pilih serangan lain.", "warning");
                UI.pause(1500);
                continue;
            }
            
            // Eksekusi serangan pemain
            UI.clear();
            UI.showBattle(pemain, musuh, lokasiSekarang.getNama(), portal);
            
            if (pilihan == 1) {
                UI.showAttackAnimation();
            } else {
                System.out.println();
            }
            
            int damage = serangan.pakai(pemain, musuh);
            UI.showLog("Mecha Z menggunakan " + serangan.getNama().split(" \\(")[0] + "!", "success");
            UI.showLog(musuh.getNama() + " menerima " + damage + " damage!", "damage");
            UI.pause(1500);
            
            pemain.kurangiSemuaJeda();
            
            if (!musuh.masihHidup()) {
                selesaiBattle(musuh);
                return;
            }
            
            // Giliran musuh
            int damageMusuh = musuh.serang(pemain);
            System.out.println();
            UI.showLog(musuh.getNama() + " " + musuh.getAksi() + "!", "warning");
            UI.showLog("Mecha Z menerima " + damageMusuh + " damage!", "damage");
            UI.pause(1500);
            
            if (!pemain.masihHidup()) {
                endingKalah("Nyawa habis. Mechamu meledak.");
                return;
            }
        }
    }
    
    private void selesaiBattle(Musuh musuh) {
        if (musuh instanceof RobotKomandan) {
            endingPahlawan();
            return;
        }
        
        int pulih = GameConstants.HEAL_PER_VICTORY;
        if (musuh instanceof RajaKaiju) {
            pulih = GameConstants.HEAL_AFTER_RAJA_KAIJU;
        }
        
        pemain.pulihkan(pulih);
        portal.kurangi();
        
        UI.clear();
        UI.showLokasi(lokasiSekarang.getNama(), musuh.getNama() + " tumbang!");
        UI.showLog(musuh.getNama() + " dikalahkan!", "success");
        UI.showLog("Nyawa pulih +" + pulih + " HP!", "heal");
        
        if (musuh instanceof RajaKaiju) {
            UI.showLog("Portal melemah drastis!", "info");
        }
        
        UI.showLog("Portal: " + portal.getSisa() + "/" + portal.getMaksimal(), "info");
        
        System.out.println();
        System.out.println("     [Enter] Lanjutkan");
        InputHelper.waitForEnter(scanner);
        
        lanjut();
    }
    
    private void lanjut() {
        if (gameOver) return;
        
        var next = lokasiSekarang.getLokasiBerikutnya();
        
        if (next.isEmpty()) {
            tawaran();
            return;
        }
        
        if (next.size() == 1) {
            masukLokasi(next.get(0));
            return;
        }
        
        // Pilihan rute
        UI.clear();
        UI.showLokasi(lokasiSekarang.getNama(), lokasiSekarang.getDeskripsi());
        
        System.out.println("     Pilih rute:");
        for (int i = 0; i < next.size(); i++) {
            Lokasi lok = next.get(i);
            String hint = lok.getNama().equals("Terowongan") ? 
                "(Kaiju kuat, pulih +" + GameConstants.HEAL_TEROWONGAN + " HP)" : 
                "(Kaiju mudah, pulih +" + GameConstants.HEAL_JALAN_RAYA + " HP)";
            System.out.println("       [" + (i+1) + "] " + lok.getNama() + " " + hint);
        }
        
        System.out.print("\n     Pilihan >> ");
        
        int pilihan = InputHelper.readInt(scanner, 1, next.size());
        
        if (pilihan != -1) {
            masukLokasi(next.get(pilihan - 1));
        } else {
            UI.showLog("Input tidak valid! Coba lagi.", "warning");
            UI.pause(1000);
            lanjut();
        }
    }
    
    private void tawaran() {
        UI.clear();
        UI.showLokasi("Tawaran", "Portal melemah… Robot Komandan turun dari langit.");
        
        System.out.println("\n     \"Pilot, bergabunglah denganku.\"");
        System.out.println("     \"Biarkan portal terbuka, dan kita kuasai dunia ini.\"");
        System.out.println();
        
        UI.showPortal(portal);
        
        System.out.println("\n     [1] [JOIN] Terima tawaran (membelot)");
        System.out.println("     [2] [FIGHT] Tolak dan bertarung!");
        System.out.print("\n     Pilihan >> ");
        
        int pilihan = InputHelper.readInt(scanner, 1, 2);
        
        if (pilihan == -1) {
            UI.showLog("Input tidak valid!", "warning");
            UI.pause(1000);
            tawaran();
            return;
        }
        
        if (pilihan == 1) {
            endingPembelot();
        } else {
            UI.clear();
            UI.showLokasi("Final Battle", "Kamu menolak! Bertarung melawan Robot Komandan.");
            UI.pause(1500);
            battle(new RobotKomandan());
        }
    }
    
    private void endingPahlawan() {
        portal.tutup();
        UI.showEnding("pahlawan", "Portal ditutup. Dunia selamat!");
        UI.showPortal(portal);
        gameOver = true;
        mainLagi();
    }
    
    private void endingPembelot() {
        UI.showEnding("pembelot", "Kamu membelot. Portal tetap terbuka…");
        gameOver = true;
        mainLagi();
    }
    
    private void endingKalah(String narasi) {
        UI.showEnding("kalah", narasi);
        gameOver = true;
        mainLagi();
    }
    
    private void mainLagi() {
        System.out.println("     [1] [REPLAY] Main Lagi");
        System.out.println("     [0] Keluar");
        System.out.print("\n     Pilihan >> ");
        
        int pilihan = InputHelper.readInt(scanner, 0, 1);
        
        if (pilihan == 1) {
            mulai();
        } else {
            System.out.println("\n     Terima kasih sudah bermain!");
            scanner.close();
            System.exit(0);
        }
    }
}
