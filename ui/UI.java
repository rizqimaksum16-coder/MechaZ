package ui;

import karakter.Pemain;
import musuh.Musuh;
import serangan.Serangan;
import game.Portal;

public class UI {
    public static final String RESET = "\033[0m";
    public static final String GREEN = "\033[32m";
    public static final String RED = "\033[31m";
    public static final String YELLOW = "\033[33m";
    public static final String CYAN = "\033[36m";
    public static final String BLUE = "\033[34m";
    public static final String PURPLE = "\033[35m";
    public static final String WHITE = "\033[37m";
    public static final String GRAY = "\033[90m";
    private static final String MARGIN = "     ";
    
    public static String getMargin() {
        return MARGIN;
    }
    
    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public static void showTitle() {
        clear();
        System.out.println();
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println();
        System.out.println(MARGIN + "                M E C H A   Z");
        System.out.println();
        System.out.println(MARGIN + "             RPG TURN-BASED GAME");
        System.out.println();
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println();
        System.out.println(MARGIN + "Portal dimensi terbuka dan Kaiju membanjiri bumi.");
        System.out.println(MARGIN + "Kamu adalah pilot mecha terakhir!");
        System.out.println();
    }
    
    public static String getHealthBar(int current, int max) {
        int bars = (int) Math.ceil((double) current / max * 10);
        bars = Math.max(0, Math.min(10, bars));
        String filled = "▓".repeat(bars);
        String empty = "░".repeat(10 - bars);
        return filled + empty;
    }
    
    public static void showBattle(Pemain pemain, Musuh musuh, String lokasi, Portal portal) {
        clear();
        
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println(MARGIN + "           MECHA Z - BATTLE SYSTEM");
        System.out.println(MARGIN + "═".repeat(70));
        System.out.printf(MARGIN + "[Lokasi] %-30s   [Portal: %d/%d]%n", 
            lokasi, portal.getSisa(), portal.getMaksimal());
        System.out.println(MARGIN + "─".repeat(70));
        System.out.println();
        
        System.out.printf(MARGIN + "    %-20s                %-20s%n",
            pemain.getNama().toUpperCase(), musuh.getNama().toUpperCase());
        System.out.println();
        
        String[] pilotArt = AsciiArt.getPilotArt();
        String[] musuhArt = AsciiArt.getMusuhArt(musuh);
        
        int maxLines = Math.max(pilotArt.length, musuhArt.length);
        for (int i = 0; i < maxLines; i++) {
            String pilotLine = i < pilotArt.length ? pilotArt[i] : "             ";
            String musuhLine = i < musuhArt.length ? musuhArt[i] : "             ";
            
            System.out.printf(MARGIN + "  %s                %s%n", pilotLine, musuhLine);
        }
        
        System.out.println();
        
        String pilotHP = getHealthBar(pemain.getNyawa(), pemain.getNyawaMaksimal());
        String musuhHP = getHealthBar(musuh.getNyawa(), musuh.getNyawaMaksimal());
        
        System.out.println(MARGIN + "  [HP] " + pilotHP + 
                         "                [HP] " + musuhHP);
        System.out.printf(MARGIN + "  HP: %3d/%-3d                       HP: %3d/%-3d%n", 
            pemain.getNyawa(), pemain.getNyawaMaksimal(), 
            musuh.getNyawa(), musuh.getNyawaMaksimal());
        System.out.println();
        
        if (musuh.giliranKuat() && musuh.masihHidup()) {
            System.out.println(MARGIN + "[!] PERINGATAN: Serangan kuat datang!");
            System.out.println();
        }
        
        System.out.println(MARGIN + "─".repeat(70));
    }
    
    public static void showMenuSerangan(Pemain pemain) {
        System.out.println();
        
        for (int i = 0; i < pemain.getDaftarSerangan().size(); i++) {
            Serangan s = pemain.getDaftarSerangan().get(i);
            String icon = i == 0 ? "[SERANG]" : "[LASER]";
            String status = s.bisaDipakai() ? "" : " (Tidak tersedia)";
            
            System.out.println(MARGIN + "  [" + (i+1) + "] " + icon + " " + s.getNama() + status);
            
            if (i == 0) {
                System.out.println(MARGIN + "      • Damage: " + pemain.getKekuatanSerang());
            } else {
                System.out.println(MARGIN + "      • Damage: " + (pemain.getKekuatanSerang() * 3));
            }
            System.out.println();
        }
        
        System.out.println(MARGIN + "  [0] [KELUAR] Keluar Pertarungan");
        System.out.println();
        System.out.println(MARGIN + "─".repeat(70));
        System.out.print("\n" + MARGIN + "Pilihan >> ");
    }
    
    public static void showLog(String message, String type) {
        String icon = "[INFO]";
        
        switch (type) {
            case "success":
                icon = "[OK]";
                break;
            case "damage":
                icon = "[HIT]";
                break;
            case "heal":
                icon = "[HEAL]";
                break;
            case "warning":
                icon = "[!]";
                break;
            case "info":
                icon = "[i]";
                break;
        }
        
        System.out.println(MARGIN + icon + " " + message);
    }
    
    public static void showEnding(String tipe, String narasi) {
        clear();
        
        String title = "PAHLAWAN";
        
        switch (tipe) {
            case "pahlawan":
                title = "*** PAHLAWAN ***";
                break;
            case "pembelot":
                title = "*** PEMBELOT ***";
                break;
            case "kalah":
                title = "*** GAME OVER ***";
                break;
        }
        
        System.out.println();
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println();
        System.out.println(MARGIN + "                 " + title);
        System.out.println();
        System.out.println(MARGIN + "         " + narasi);
        System.out.println();
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println();
    }
    
    public static void showLokasi(String nama, String deskripsi) {
        System.out.println();
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println(MARGIN + "[Lokasi] " + nama);
        System.out.println(MARGIN + deskripsi);
        System.out.println(MARGIN + "═".repeat(70));
        System.out.println();
    }
    
    public static void showPortal(Portal portal) {
        String[] art = AsciiArt.getPortalArt(portal.getSisa());
        
        System.out.println();
        for (String line : art) {
            System.out.println(MARGIN + "    " + line);
        }
        System.out.println();
    }
    
    public static void showAttackAnimation() {
        System.out.println();
        System.out.print(MARGIN + "  Serangan: ");
        String[] frames = new String[]{"*", "**", "***", "****", "*****"};
        for (String frame : frames) {
            System.out.print(frame + " ");
            pause(200);
        }
        System.out.println();
    }
}
