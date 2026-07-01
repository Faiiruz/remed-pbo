public class Netflix extends LayananStreaming {

    public Netflix(String nama, double hargaDasar) {
        super(nama, hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
        return hargaDasar + (hargaDasar * 0.10);
    }
}
