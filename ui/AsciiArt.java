package ui;

import musuh.*;

public class AsciiArt {
    public static String[] getPilotArt() {
        return new String[] {
            "   ░░██░░    ",
            "   ░████░    ",
            "   ██◉◉██    ",
            "   ██████    ",
            " ████████    ",
            " ██████████  ",
            " ░██████░    ",
            " ░██░░██░    ",
            " ██░░░░██    "
        };
    }
    
    public static String[] getKaijuKecilArt() {
        return new String[] {
            "   ░░██░░    ",
            "   ██████    ",
            "   █●██●█    ",
            "   ██████    ",
            "   ██████    ",
            "   ░████░    ",
            "   ░█░░█░    ",
            "   █░░░░█    ",
            "   █░░░░█    "
        };
    }
    
    public static String[] getKaijuSedangArt() {
        return new String[] {
            "   ░██████░  ",
            "   ████████  ",
            "   ██●██●██  ",
            "   ████████  ",
            "   ██████████",
            "   ░██████░  ",
            "   ██░░░░██  ",
            "   ██░░░░██  ",
            "            "
        };
    }
    
    public static String[] getRajaKaijuArt() {
        return new String[] {
            " ██░░░░░░██  ",
            " ░████████░  ",
            " ░██▓▓▓▓██░  ",
            " ██●████●██  ",
            " ████████████",
            " ██████████  ",
            "██████████████",
            " ░██████████░",
            " ░██░░░░██░  ",
            " ██░░░░░░██  ",
            " ██░░░░░░██  "
        };
    }
    
    public static String[] getRobotKomandanArt() {
        return new String[] {
            " ░░██████░░  ",
            " ░████████░  ",
            " ░██◉██◉██░  ",
            " ██████████  ",
            "████████████████",
            "██████████████",
            "════██████████════",
            " ░██████████░",
            " ░░████████░░",
            " ░░██░░░░██░░",
            " ░██░░░░░░██░",
            " ░██░░░░░░██░",
            " ██░░░░░░░░██"
        };
    }
    
    public static String[] getMusuhArt(Musuh musuh) {
        if (musuh instanceof KaijuKecil) {
            return getKaijuKecilArt();
        } else if (musuh instanceof KaijuSedang) {
            return getKaijuSedangArt();
        } else if (musuh instanceof RajaKaiju) {
            return getRajaKaijuArt();
        } else if (musuh instanceof RobotKomandan) {
            return getRobotKomandanArt();
        }
        return new String[0];
    }
    
    public static String[] getPortalArt(int sisa) {
        switch (sisa) {
            case 3:
                return new String[] {
                    "    ◎━━━━━━━━━━━━━◎    ",
                    "   ◎  ░░▒▒▓▓▓▒▒░░  ◎   ",
                    "  ◎  ░▒▓▓█████▓▓▒░  ◎  ",
                    "  ◎  ▒▓██ 3/3 ██▓▒  ◎  ",
                    "  ◎  ░▒▓▓█████▓▓▒░  ◎  ",
                    "   ◎  ░░▒▒▓▓▓▒▒░░  ◎   ",
                    "    ◎━━━━━━━━━━━━━◎    "
                };
            case 2:
                return new String[] {
                    "    ◎━━━━━━━━━━━━━◎    ",
                    "   ◎  ░░▒▒▒▒▒░░  ◎     ",
                    "  ◎  ░▒▓▓▓▓▓▓▒░  ◎     ",
                    "  ◎  ▒▓█ 2/3 █▓▒  ◎    ",
                    "  ◎  ░▒▓▓▓▓▓▓▒░  ◎     ",
                    "   ◎  ░░▒▒▒▒▒░░  ◎     ",
                    "    ◎━━━━━━━━━━━━━◎    "
                };
            case 1:
                return new String[] {
                    "    ◎━━━━━━━━━━━━━◎    ",
                    "   ◎  ░░░▒▒▒░░░  ◎     ",
                    "  ◎  ░░▒▒▒▒▒▒░░  ◎     ",
                    "  ◎  ░▒▒ 1/3 ▒▒░  ◎    ",
                    "  ◎  ░░▒▒▒▒▒▒░░  ◎     ",
                    "   ◎  ░░░▒▒▒░░░  ◎     ",
                    "    ◎━━━━━━━━━━━━━◎    "
                };
            default:
                return new String[] {
                    "    ◎━━━━━━━━━━━━━◎    ",
                    "   ◎   · · · · ·   ◎   ",
                    "  ◎  · · · · · ·  ◎    ",
                    "  ◎  · · 0/3 · ·  ◎    ",
                    "  ◎  · · · · · ·  ◎    ",
                    "   ◎   · · · · ·   ◎   ",
                    "    ◎━━━━━━━━━━━━━◎    "
                };
        }
    }
}
