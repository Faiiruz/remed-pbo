public abstract class LayananStreaming {
    protected String nama;
    protected double hargaDasar;

    public LayananStreaming(String nama, double hargaDasar) {
        this.nama = nama;
        this.hargaDasar = hargaDasar;
    }

    public void tampilkanLayanan() {
        System.out.println("Layanan: " + nama);
    }

    public abstract double hitungTotalBiaya();
}
