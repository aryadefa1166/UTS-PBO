package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard lotre = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        lotre.displayBoard();

        boolean isPlaying = true;

        while (isPlaying) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom) : ");

            // Perbaikan Arsitektur: Membaca satu baris utuh untuk mencegah desync buffer
            String inputLine = scanner.nextLine().trim();

            // Cegah error jika user hanya menekan Enter tanpa isi
            if (inputLine.isEmpty()) continue;

            // Pecah string berdasarkan spasi berlebih (regex)
            String[] parts = inputLine.split("\\s+");

            // Validasi mutlak harus 2 angka
            if (parts.length != 2) {
                System.out.println("Input tidak valid! Harap masukkan tepat 2 angka (contoh: 0 1).");
                continue;
            }

            try {
                // Parsing manual memastikan tidak ada buffer sisa di background
                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);

                boolean isSafe = lotre.guess(row, col);

                if (!isSafe) {
                    System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                    lotre.displayBoard();
                    isPlaying = false;
                } else if (lotre.isGameOver()) {
                    if (lotre.isWin()) {
                        System.out.println("Selamat anda menang");
                        lotre.displayBoard();
                    }
                    isPlaying = false;
                } else {
                    lotre.displayBoard();
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka murni!");
            }
        }
        scanner.close();
    }
}