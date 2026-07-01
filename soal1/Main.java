import java.util.Scanner;

public class Main {

    public static void cetakInformasi(LayananStreaming layanan) {
        layanan.tampilkanLayanan();
        System.out.println("Total Biaya: " + layanan.hitungTotalBiaya());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String jenis = scanner.nextLine().trim();
        String nama = scanner.nextLine().trim();
        double hargaDasar = Double.parseDouble(scanner.nextLine().trim());

        LayananStreaming layanan;

        if (jenis.equalsIgnoreCase("Netflix")) {
            layanan = new Netflix(nama, hargaDasar);
        } else if (jenis.equalsIgnoreCase("Spotify")) {
            layanan = new Spotify(nama, hargaDasar);
        } else {
            System.out.println("Jenis layanan tidak dikenal.");
            scanner.close();
            return;
        }

        cetakInformasi(layanan);
        scanner.close();
    }
}
