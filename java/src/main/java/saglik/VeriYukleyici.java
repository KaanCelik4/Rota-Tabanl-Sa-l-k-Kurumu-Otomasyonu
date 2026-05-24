package saglik;

import java.util.Arrays;

public class VeriYukleyici {

    /**
     * İstanbul Anadolu Yakası sağlık kurumlarını içeren
     * hazır bir Graf nesnesi döndürür.
     */
    public static Graf grafOlustur() {
        Graf graf = new Graf();

        // ── Hastaneler ──────────────────────────────────────────────
        graf.hastaneEkle(new Hastane(0,  "Kartal Eğitim ve Araştırma Hastanesi",              40.8913, 29.1860, "devlet", Arrays.asList("acil","ortopedi","kardiyoloji","cocuk","kadin")));
        graf.hastaneEkle(new Hastane(1,  "Göztepe Prof. Dr. Süleyman Yalçın Şehir Hastanesi", 40.9700, 29.0680, "devlet", Arrays.asList("acil","kardiyoloji","ortopedi","kadin","cocuk")));
        graf.hastaneEkle(new Hastane(2,  "Ümraniye Eğitim ve Araştırma Hastanesi",             41.0187, 29.1245, "devlet", Arrays.asList("acil","kardiyoloji","cocuk","kadin")));
        graf.hastaneEkle(new Hastane(3,  "Pendik Eğitim ve Araştırma Hastanesi",               40.8750, 29.2310, "devlet", Arrays.asList("acil","ortopedi","kadin","cocuk")));
        graf.hastaneEkle(new Hastane(4,  "Acıbadem Kadıköy Hastanesi",                         40.9870, 29.0320, "ozel",   Arrays.asList("kardiyoloji","ortopedi","kadin","cocuk")));
        graf.hastaneEkle(new Hastane(5,  "Acıbadem Üsküdar Hastanesi",                         41.0240, 29.0140, "ozel",   Arrays.asList("kardiyoloji","acil","ortopedi")));
        graf.hastaneEkle(new Hastane(6,  "Medicana Ataşehir Hastanesi",                        40.9930, 29.1120, "ozel",   Arrays.asList("kardiyoloji","ortopedi","kadin")));
        graf.hastaneEkle(new Hastane(7,  "Medical Park Kadıköy Hastanesi",                     40.9810, 29.0410, "ozel",   Arrays.asList("acil","cocuk","kadin")));
        graf.hastaneEkle(new Hastane(8,  "Maltepe Devlet Hastanesi",                           40.9330, 29.1320, "devlet", Arrays.asList("acil","ortopedi","cocuk")));
        graf.hastaneEkle(new Hastane(9,  "Sultanbeyli Devlet Hastanesi",                       40.9640, 29.2690, "devlet", Arrays.asList("acil","cocuk","kadin")));
        graf.hastaneEkle(new Hastane(10, "Kadıköy Sağlık Merkezi",                             40.9900, 29.0280, "merkez", Arrays.asList("cocuk","kadin")));
        graf.hastaneEkle(new Hastane(11, "Ataşehir Sağlık Merkezi",                            40.9820, 29.1180, "merkez", Arrays.asList("cocuk","kadin","ortopedi")));
        graf.hastaneEkle(new Hastane(12, "Tuzla Devlet Hastanesi",                             40.8210, 29.2990, "devlet", Arrays.asList("acil","ortopedi","cocuk")));
        graf.hastaneEkle(new Hastane(13, "Sancaktepe Şehir Hastanesi",                        41.0010, 29.2340, "devlet", Arrays.asList("acil","kardiyoloji","ortopedi","kadin","cocuk")));

        // ── Komşuluk kenarları (yol bağlantıları) ───────────────────
        graf.kenarEkle(0,  8);
        graf.kenarEkle(0,  3);
        graf.kenarEkle(1,  10);
        graf.kenarEkle(1,  4);
        graf.kenarEkle(1,  7);
        graf.kenarEkle(1,  11);
        graf.kenarEkle(2,  11);
        graf.kenarEkle(2,  6);
        graf.kenarEkle(2,  13);
        graf.kenarEkle(3,  12);
        graf.kenarEkle(3,  13);
        graf.kenarEkle(4,  7);
        graf.kenarEkle(4,  10);
        graf.kenarEkle(5,  10);
        graf.kenarEkle(5,  1);
        graf.kenarEkle(6,  11);
        graf.kenarEkle(6,  2);
        graf.kenarEkle(8,  11);
        graf.kenarEkle(9,  13);
        graf.kenarEkle(10, 11);
        graf.kenarEkle(12, 3);
        graf.kenarEkle(13, 9);
        graf.kenarEkle(13, 2);

        return graf;
    }
}
