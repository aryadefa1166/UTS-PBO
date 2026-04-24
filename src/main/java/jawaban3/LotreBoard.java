package jawaban3;

import java.util.Random;

public class LotreBoard {
    // Atribut wajib sesuai soal
    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;

    // Konstanta ukuran papan biar gak ada "Magic Number"
    private final int ROWS = 4;
    private final int COLS = 5;

    public LotreBoard() {
        board = new char[ROWS][COLS];
        revealed = new boolean[ROWS][COLS];
        data = new int[ROWS][COLS];
        generateBoard();
    }

    // Fungsi bikin papan awal dan taruh 2 bom acak
    public void generateBoard() {
        // Set semua kotak jadi tertutup (*) dan aman (0)
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = '*';
                data[i][j] = 0;
                revealed[i][j] = false;
            }
        }

        // Randomizer buat 2 bom (Big O: O(1) expected time)
        Random rand = new Random();
        int bombsPlaced = 0;
        while (bombsPlaced < 2) {
            int r = rand.nextInt(ROWS);
            int c = rand.nextInt(COLS);

            // Kalau kotak belum ada bom, taruh bom (1)
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bombsPlaced++;
            }
        }
    }

    // Menampilkan UI papan ke terminal
    public void displayBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j] + "  ");
            }
            System.out.println();
        }
    }

    // Proses tebakan pemain
    public boolean guess(int row, int col) {
        // Validasi input biar gak OutOfBounds (Error Index)
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) {
            System.out.println("Koordinat di luar batas! Masukkan baris (0-3) dan kolom (0-4).");
            return true; // Return true biar game gak langsung game over karna typo
        }

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            board[row][col] = 'X'; // Sesuai syarat: X jika bom
            return false; // Kena bom = false
        } else {
            board[row][col] = 'O'; // Sesuai syarat: O jika aman
            System.out.println("Kotak Aman");
            return true;
        }
    }

    // Cek apakah game udah selesai (Kena bom atau menang)
    public boolean isGameOver() {
        int safeRevealed = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (revealed[i][j] && data[i][j] == 1) {
                    return true; // Kena bom
                }
                if (revealed[i][j] && data[i][j] == 0) {
                    safeRevealed++;
                }
            }
        }
        // Menang kalau berhasil buka 18 kotak aman
        return safeRevealed == 18;
    }

    // Getter untuk mengecek status menang di Main class
    public boolean isWin() {
        int safeRevealed = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (revealed[i][j] && data[i][j] == 0) safeRevealed++;
            }
        }
        return safeRevealed == 18;
    }
}