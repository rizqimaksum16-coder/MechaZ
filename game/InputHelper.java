package game;

import java.util.Scanner;

public class InputHelper {
    
    /**
     * Membaca input integer dengan validasi
     * @param scanner Scanner instance
     * @param min Nilai minimum yang valid
     * @param max Nilai maksimum yang valid
     * @return Integer yang valid atau -1 jika invalid
     */
    public static int readInt(Scanner scanner, int min, int max) {
        try {
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.nextLine(); // Consume invalid input
            }
        } catch (Exception e) {
            scanner.nextLine(); // Clear buffer
        }
        return -1;
    }
    
    /**
     * Membaca konfirmasi Y/N
     * @param scanner Scanner instance
     * @return true jika Y, false jika N atau invalid
     */
    public static boolean readConfirmation(Scanner scanner) {
        try {
            String input = scanner.nextLine().trim().toUpperCase();
            return input.equals("Y") || input.equals("YES");
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Menunggu user menekan Enter
     * @param scanner Scanner instance
     */
    public static void waitForEnter(Scanner scanner) {
        try {
            scanner.nextLine();
        } catch (Exception e) {
            // Ignore
        }
    }
}
