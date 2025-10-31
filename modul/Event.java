package modul;
//pakai move to biar lebih mudah dipahami
public class Event {
    //encapsulation
    private String nama;
    private String lokasi;
    private double hargaTiket;
    private int sisaTiket;

    public Event(String nama, String lokasi, double hargaTiket, int sisaTiket) {
        this.setNama(nama);
        this.setLokasi(lokasi);
        this.setHargaTiket(hargaTiket);
        this.setSisaTiket(sisaTiket);
    }



    public boolean pesanTiket(int jumlah) {
        if (jumlah <= getSisaTiket()) {
            setSisaTiket(getSisaTiket() - jumlah);
            return true;
        }
        return false;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHargaTiket() {
        return hargaTiket;
    }

    public void setHargaTiket(double hargaTiket) {
        this.hargaTiket = hargaTiket;
    }

    public int getSisaTiket() {
        return sisaTiket;
    }

    public void setSisaTiket(int sisaTiket) {
        this.sisaTiket = sisaTiket;
    }
}
