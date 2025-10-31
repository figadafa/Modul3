package modul;
//pakai move to biar lebih mudah dipahami
public class Pemesanan {
    String namaPembeli;
    Event event;
    int jumlahTiket;
    double totalHarga;

    public Pemesanan(String namaPembeli, Event event, int jumlahTiket) {
        //gunakan extract method untuk validasi
        ValidateInput(namaPembeli, event, jumlahTiket);

        this.namaPembeli = namaPembeli;
        this.event = event;
        this.jumlahTiket = jumlahTiket;
        this.totalHarga = jumlahTiket * event.getHargaTiket();
    }

    private void ValidateInput(String namaPembeli, Event event, int jumlahTiket) {
        if (namaPembeli == null || namaPembeli.isBlank())
            throw new IllegalArgumentException("Nama pembeli wajib diisi!");

        if (jumlahTiket < 0)
            throw new IllegalArgumentException("jumlah tidak boleh negatif!");

    }

    public void tampilkanStruk() {
        System.out.println("\n===== STRUK PEMESANAN =====");
        System.out.println("Nama Pembeli : " + namaPembeli);
        System.out.println("Nama Event   : " + event.getNama());
        System.out.println("Lokasi       : " + event.getLokasi());
        System.out.println("Jumlah Tiket : " + jumlahTiket);
        System.out.println("Total Harga  : Rp" + totalHarga);
        System.out.println("============================\n");
    }
}
