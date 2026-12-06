package com.kampus.kamusmini;

/**
 * Exception khusus ketika kata yang dicari tidak tersedia di kamus.
 */
public class KataTidakDitemukanException extends Exception {
    public KataTidakDitemukanException(String kata) {
        super("Kata '" + kata + "' tidak ditemukan.");
    }
}
