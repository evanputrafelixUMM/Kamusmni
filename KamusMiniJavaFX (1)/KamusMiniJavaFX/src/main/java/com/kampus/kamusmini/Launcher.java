package com.kampus.kamusmini;

/**
 * Kelas peluncur untuk IntelliJ IDEA.
 *
 * Jika MainApp (turunan Application) dijalankan langsung lewat main(),
 * sering muncul error "JavaFX runtime components are missing".
 * Dengan kelas peluncur terpisah ini, tombol Run (Shift+F10) di IntelliJ
 * langsung berfungsi tanpa pengaturan VM options.
 */
public class Launcher {
    public static void main(String[] args) {
        MainApp.main(args);
    }
}
