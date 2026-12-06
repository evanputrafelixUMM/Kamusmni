package com.kampus.kamusmini;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Kamus Mini Inggris -> Indonesia (JavaFX + HashMap).
 * Tampilan mengikuti "Contoh Tampilan Program" pada soal tugas.
 */
public class MainApp extends Application {

    private final Map<String, String> kamus = new HashMap<>();

    private TextField inputKata;
    private Label judulHasil;
    private Label outputArti;
    private VBox panelHasil;

    @Override
    public void start(Stage stage) {
        isiKamus();

        Label judul = new Label("Kamus Mini");
        judul.setStyle(
                "-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #182635;"
        );

        Label subjudul = new Label("Inggris ke Indonesia");
        subjudul.setStyle("-fx-font-size: 15px; -fx-text-fill: #475569;");

        VBox header = new VBox(3, judul, subjudul);

        Label labelKata = new Label("Kata bahasa Inggris");
        labelKata.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        inputKata = new TextField();
        inputKata.setPromptText("Masukkan kata bahasa Inggris");
        inputKata.setPrefHeight(40);
        inputKata.setStyle(
                "-fx-background-color: white; -fx-background-radius: 6;"
                + "-fx-border-color: #AAB4C0; -fx-border-radius: 6;"
                + "-fx-padding: 8 12; -fx-font-size: 14px;"
        );
        labelKata.setLabelFor(inputKata);
        HBox.setHgrow(inputKata, Priority.ALWAYS);

        Button tombolCari = new Button("Cari");
        tombolCari.setPrefSize(85, 40);
        tombolCari.setDefaultButton(true);
        tombolCari.setStyle(
                "-fx-background-color: #1478EA; -fx-background-radius: 6;"
                + "-fx-text-fill: white; -fx-font-weight: bold;"
                + "-fx-font-size: 14px; -fx-cursor: hand;"
        );
        tombolCari.setOnAction(e -> terjemahkan());

        HBox barisCari = new HBox(10, inputKata, tombolCari);
        VBox form = new VBox(7, labelKata, barisCari);

        judulHasil = new Label();
        outputArti = new Label();
        outputArti.setWrapText(true);

        panelHasil = new VBox(5, judulHasil, outputArti);
        panelHasil.setPadding(new Insets(14, 16, 14, 16));
        tampilkanHasil("Hasil terjemahan", "Masukkan kata untuk melihat artinya.", false);

        Label footer = new Label("Copyright by UMM 2026");
        footer.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748B;");

        VBox root = new VBox(18, header, form, panelHasil, footer);
        root.setPadding(new Insets(24));
        root.setStyle("-fx-background-color: #F8FAFC; -fx-font-family: 'Segoe UI';");

        stage.setTitle("Kamus Mini");
        stage.setScene(new Scene(root, 490, 320));
        stage.setResizable(false);
        stage.show();
        inputKata.requestFocus();
    }

    private void terjemahkan() {
        String kata = inputKata.getText().trim().toLowerCase(Locale.ROOT);

        if (kata.isEmpty()) {
            tampilkanHasil("Kolom kata kosong",
                    "Silakan masukkan kata terlebih dahulu.", true);
            inputKata.requestFocus();
            return;
        }

        try {
            String arti = kamus.get(kata);

            if (arti == null) {
                throw new KataTidakDitemukanException(kata);
            }

            tampilkanHasil("Hasil terjemahan", arti, false);
        } catch (KataTidakDitemukanException ex) {
            tampilkanHasil("Terjemahan tidak ditemukan",
                    "Kata tidak ada di kamus", true);
        }
    }

    private void tampilkanHasil(String judul, String isi, boolean peringatan) {
        String warnaPanel = peringatan ? "#FFE8D6" : "#E3F1FF";
        String warnaJudul = peringatan ? "#9A3412" : "#334155";

        panelHasil.setStyle(
                "-fx-background-color: " + warnaPanel + "; -fx-background-radius: 8;"
        );

        judulHasil.setText(judul);
        judulHasil.setStyle("-fx-font-size: 14px; -fx-text-fill: " + warnaJudul + ";");

        outputArti.setText(isi);
        outputArti.setStyle(
                "-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #182635;"
        );
    }

    private void isiKamus() {
        kamus.put("about", "tentang");
        kamus.put("above", "di atas");
        kamus.put("account", "akun");
        kamus.put("achieve", "mencapai");
        kamus.put("actually", "sebenarnya");
        kamus.put("address", "alamat");
        kamus.put("after", "setelah");
        kamus.put("again", "lagi");
        kamus.put("agree", "setuju");
        kamus.put("air", "udara");
        kamus.put("almost", "hampir");
        kamus.put("alone", "sendirian");
        kamus.put("amazing", "menakjubkan");
        kamus.put("animal", "hewan");
        kamus.put("answer", "jawaban");
        kamus.put("apple", "apel");
        kamus.put("april", "April");
        kamus.put("area", "daerah");
        kamus.put("artist", "seniman");
        kamus.put("ask", "bertanya");
        kamus.put("attention", "perhatian");
        kamus.put("autumn", "musim gugur");
        kamus.put("available", "tersedia");
        kamus.put("back", "belakang");
        kamus.put("bad", "buruk");
        kamus.put("bag", "tas");
        kamus.put("beautiful", "cantik / indah");
        kamus.put("because", "karena");
        kamus.put("become", "menjadi");
        kamus.put("bed", "tempat tidur");
        kamus.put("begin", "memulai");
        kamus.put("believe", "percaya");
        kamus.put("best", "terbaik");
        kamus.put("better", "lebih baik");
        kamus.put("between", "di antara");
        kamus.put("bird", "burung");
        kamus.put("birthday", "ulang tahun");
        kamus.put("blue", "biru");
        kamus.put("book", "buku");
        kamus.put("breakfast", "sarapan");
        kamus.put("build", "membangun");
        kamus.put("busy", "sibuk");
        kamus.put("buy", "membeli");
        kamus.put("camera", "kamera");
        kamus.put("car", "mobil");
        kamus.put("careful", "hati-hati");
        kamus.put("cat", "kucing");
        kamus.put("chair", "kursi");
        kamus.put("cheap", "murah");
        kamus.put("child", "anak");
        kamus.put("clean", "bersih");
        kamus.put("close", "menutup");
        kamus.put("cloud", "awan");
        kamus.put("cold", "dingin");
        kamus.put("college", "perguruan tinggi");
        kamus.put("come", "datang");
        kamus.put("cook", "memasak");
        kamus.put("country", "negara");
        kamus.put("create", "membuat");
        kamus.put("cry", "menangis");
        kamus.put("culture", "budaya");
        kamus.put("danger", "bahaya");
        kamus.put("dark", "gelap");
        kamus.put("day", "hari");
        kamus.put("decide", "memutuskan");
        kamus.put("delicious", "lezat");
        kamus.put("difficult", "sulit");
        kamus.put("doctor", "dokter");
        kamus.put("dog", "anjing");
        kamus.put("dream", "mimpi");
        kamus.put("drink", "minum");
        kamus.put("earth", "bumi");
        kamus.put("easy", "mudah");
        kamus.put("eat", "makan");
        kamus.put("egg", "telur");
        kamus.put("eight", "delapan");
        kamus.put("empty", "kosong");
        kamus.put("enjoy", "menikmati");
        kamus.put("enough", "cukup");
        kamus.put("example", "contoh");
        kamus.put("excellent", "sangat baik");
        kamus.put("exercise", "olahraga");
        kamus.put("experience", "pengalaman");
        kamus.put("family", "keluarga");
        kamus.put("fast", "cepat");
        kamus.put("father", "ayah");
        kamus.put("favorite", "favorit");
        kamus.put("few", "sedikit");
        kamus.put("find", "menemukan");
        kamus.put("flower", "bunga");
        kamus.put("food", "makanan");
        kamus.put("friend", "teman");
        kamus.put("game", "permainan");
        kamus.put("garden", "kebun");
        kamus.put("beautifully", "dengan indah");
        kamus.put("give", "memberi");
        kamus.put("glass", "gelas");
        kamus.put("good", "baik");
        kamus.put("government", "pemerintah");
        kamus.put("great", "hebat");
        kamus.put("happy", "bahagia");
        kamus.put("hard", "sulit / keras");
        kamus.put("hello", "halo");
        kamus.put("help", "membantu");
        kamus.put("history", "sejarah");
        kamus.put("hope", "harapan");
        kamus.put("hospital", "rumah sakit");
        kamus.put("hot", "panas");
        kamus.put("house", "rumah");
        kamus.put("important", "penting");
        kamus.put("improve", "meningkatkan");
        kamus.put("internet", "internet");
        kamus.put("island", "pulau");
        kamus.put("job", "pekerjaan");
        kamus.put("key", "kunci");
        kamus.put("kind", "baik hati");
        kamus.put("know", "tahu");
        kamus.put("language", "bahasa");
        kamus.put("large", "besar");
        kamus.put("library", "perpustakaan");
        kamus.put("life", "kehidupan");
        kamus.put("light", "cahaya");
        kamus.put("little", "kecil");
        kamus.put("love", "cinta");
        kamus.put("machine", "mesin");
        kamus.put("man", "pria");
        kamus.put("market", "pasar");
        kamus.put("meaning", "arti");
        kamus.put("meet", "bertemu");
        kamus.put("money", "uang");
        kamus.put("month", "bulan");
        kamus.put("morning", "pagi");
        kamus.put("mountain", "gunung");
        kamus.put("movie", "film");
        kamus.put("music", "musik");
        kamus.put("nature", "alam");
        kamus.put("near", "dekat");
        kamus.put("need", "membutuhkan");
        kamus.put("never", "tidak pernah");
        kamus.put("new", "baru");
        kamus.put("noise", "kebisingan");
        kamus.put("number", "angka");
        kamus.put("often", "sering");
        kamus.put("old", "tua / lama");
        kamus.put("open", "membuka");
        kamus.put("page", "halaman");
        kamus.put("paper", "kertas");
        kamus.put("parent", "orang tua");
        kamus.put("people", "orang-orang");
        kamus.put("person", "orang");
        kamus.put("picture", "gambar");
        kamus.put("place", "tempat");
        kamus.put("plant", "tanaman");
        kamus.put("please", "silakan");
        kamus.put("popular", "populer");
        kamus.put("question", "pertanyaan");
        kamus.put("quick", "cepat");
        kamus.put("rain", "hujan");
        kamus.put("red", "merah");
        kamus.put("remember", "mengingat");
        kamus.put("restaurant", "restoran");
        kamus.put("road", "jalan");
        kamus.put("room", "ruangan");
        kamus.put("school", "sekolah");
        kamus.put("science", "ilmu pengetahuan");
        kamus.put("sea", "laut");
        kamus.put("see", "melihat");
        kamus.put("sentence", "kalimat");
        kamus.put("sister", "saudara perempuan");
        kamus.put("sleep", "tidur");
        kamus.put("small", "kecil");
        kamus.put("student", "siswa");
        kamus.put("study", "belajar");
        kamus.put("summer", "musim panas");
        kamus.put("table", "meja");
        kamus.put("teacher", "guru");
        kamus.put("telephone", "telepon");
        kamus.put("thank", "berterima kasih");
        kamus.put("thing", "benda");
        kamus.put("today", "hari ini");
        kamus.put("tomorrow", "besok");
        kamus.put("understand", "memahami");
        kamus.put("university", "universitas");
        kamus.put("use", "menggunakan");
        kamus.put("vegetable", "sayuran");
        kamus.put("visit", "mengunjungi");
        kamus.put("wait", "menunggu");
        kamus.put("warm", "hangat");
        kamus.put("water", "air");
        kamus.put("week", "minggu");
        kamus.put("welcome", "selamat datang");
        kamus.put("white", "putih");
        kamus.put("winter", "musim dingin");
        kamus.put("woman", "wanita");
        kamus.put("world", "dunia");
        kamus.put("write", "menulis");
        kamus.put("year", "tahun");
        kamus.put("yes", "ya");
        kamus.put("young", "muda");
        kamus.put("zoo", "kebun binatang");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
