public class Spotify extends LayananStreaming {

    public Spotify(String nama, double hargaDasar) {
        super(nama, hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
        return hargaDasar + 5000;
    }
}
