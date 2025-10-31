
import modul.Event;
import modul.Pemesanan;

import java.util.*;


public class SistemPemesananTiket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Event> daftarEvent = new ArrayList<>();
        Event e;
        //kita surrond code dengan try catch biar lebih aman
        try {
            daftarEvent.add(new Event("Konser Coldplay", "Jakarta", 1500000, 50));
            daftarEvent.add(new Event("Sound of Java", "Malang", 250000, 100));
            daftarEvent.add(new Event("Jazz Night", "Surabaya", 400000, 75));

            System.out.println("===== DAFTAR EVENT =====");
            for (int i = 0; i < daftarEvent.size(); i++) {
                e = daftarEvent.get(i);
                //introduce variable karena stringnya kepanjangan
                String InfoEvent = (i + 1) + ". " + e.getNama() + " - " + e.getLokasi() + " (Rp " + e.getHargaTiket() + ", Sisa " + e.getSisaTiket() + ")";
                System.out.println(InfoEvent);
            }

            System.out.print("\nMasukkan nomor event yang ingin dipesan: ");
            int pilihan = sc.nextInt();
            sc.nextLine();


            if (pilihan < 1 || pilihan > daftarEvent.size()) {
                System.out.println("Event tidak ditemukan!");
                return;
            }

            Event eventDipilih = daftarEvent.get(pilihan - 1);
            System.out.print("Masukkan nama pembeli: ");
            String nama = sc.nextLine();
            //extract method supaya mencegah inputan selain angka
            int jumlah = TiketValidate(sc, "Masukan Jumlah tiket:");

            if (eventDipilih.pesanTiket(jumlah)) {
                Pemesanan pesanan = new Pemesanan(nama, eventDipilih, jumlah);
                pesanan.tampilkanStruk();
            } else {
                System.out.println("Maaf, tiket tidak mencukupi!");
            }
        } catch (IllegalArgumentException ex){
            System.out.println("Error: " + ex.getMessage());

        } finally{
            sc.close();
        }

    }

    private static int TiketValidate(Scanner sc,String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                int angka = sc.nextInt();
                sc.nextLine();
                return angka;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka. Coba lagi!");
                sc.nextLine();
            }
        }
    }
}
