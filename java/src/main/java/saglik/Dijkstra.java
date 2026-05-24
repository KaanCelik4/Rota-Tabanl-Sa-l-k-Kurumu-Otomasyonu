package saglik;

import java.util.*;

public class Dijkstra {

    // Rota sonucunu tutan iç sınıf
    public static class RotaSonucu {
        private List<Hastane> rota;
        private double        toplamMesafe;
        private Hastane       enYakinHastane;

        public RotaSonucu(List<Hastane> rota, double toplamMesafe, Hastane enYakin) {
            this.rota           = rota;
            this.toplamMesafe   = toplamMesafe;
            this.enYakinHastane = enYakin;
        }

        public List<Hastane> getRota()           { return rota; }
        public double        getToplamMesafe()   { return toplamMesafe; }
        public Hastane       getEnYakinHastane() { return enYakinHastane; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("=== ROTA SONUCU ===\n");
            sb.append(String.format("En yakın kurum : %s\n", enYakinHastane.getAd()));
            sb.append(String.format("Toplam mesafe  : %.2f km\n", toplamMesafe));
            sb.append("Rota           : ");
            for (int i = 0; i < rota.size(); i++) {
                sb.append(rota.get(i).getAd());
                if (i < rota.size() - 1) sb.append(" → ");
            }
            return sb.toString();
        }
    }

    private Graf graf;

    public Dijkstra(Graf graf) {
        this.graf = graf;
    }

    /**
     * Kullanıcı konumundan filtreye uyan en yakın hastaneyi bulur.
     * Önce düğüm olarak "kullanıcı konumu" eklenir, sonra Dijkstra çalıştırılır.
     *
     * @param kullaniciLat kullanıcı enlemi
     * @param kullaniciLng kullanıcı boylamı
     * @param turFiltre    "hepsi" / "devlet" / "ozel" / "merkez"
     * @param uzmanlikFiltre "hepsi" / "acil" / "kardiyoloji" / ...
     * @return RotaSonucu nesnesi, bulunamazsa null
     */
    public RotaSonucu enYakiniBul(double kullaniciLat, double kullaniciLng,
                                   String turFiltre, String uzmanlikFiltre) {

        // Geçici "kullanıcı düğümü" id = -1
        final int KULLANICI_ID = -1;

        // Mesafe ve önceki düğüm haritaları
        Map<Integer, Double>  mesafeler = new HashMap<>();
        Map<Integer, Integer> onceki    = new HashMap<>();
        Set<Integer>          ziyaret   = new HashSet<>();

        // Öncelik kuyruğu: (mesafe, id)
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> mesafeler.get(a[0])));

        // Tüm düğümleri sonsuz mesafeyle başlat
        mesafeler.put(KULLANICI_ID, 0.0);
        for (Hastane h : graf.tumHastaneler()) {
            mesafeler.put(h.getId(), Double.MAX_VALUE);
        }

        pq.offer(new int[]{KULLANICI_ID});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];

            if (ziyaret.contains(u)) continue;
            ziyaret.add(u);

            // Komşuları bul
            List<Kenar> komsuKenarlar;
            if (u == KULLANICI_ID) {
                // Kullanıcıdan tüm hastanelere geçici kenar oluştur
                komsuKenarlar = new ArrayList<>();
                for (Hastane h : graf.tumHastaneler()) {
                    double d = hesaplaKullaniciMesafe(kullaniciLat, kullaniciLng, h.getLat(), h.getLng());
                    komsuKenarlar.add(new Kenar(h.getId(), d));
                }
            } else {
                komsuKenarlar = graf.getKomsuListesi(u);
            }

            for (Kenar kenar : komsuKenarlar) {
                int    v         = kenar.getHedefId();
                double yeniMesafe = mesafeler.get(u) + kenar.getAgirlik();

                if (yeniMesafe < mesafeler.getOrDefault(v, Double.MAX_VALUE)) {
                    mesafeler.put(v, yeniMesafe);
                    onceki.put(v, u);
                    pq.offer(new int[]{v});
                }
            }
        }

        // Filtreye uyan en yakın hastaneyi seç
        Hastane enYakin    = null;
        double  minMesafe  = Double.MAX_VALUE;

        for (Hastane h : graf.tumHastaneler()) {
            if (!h.turUygunMu(turFiltre))         continue;
            if (!h.uzmanlikVarMi(uzmanlikFiltre)) continue;

            double d = mesafeler.getOrDefault(h.getId(), Double.MAX_VALUE);
            if (d < minMesafe) {
                minMesafe = d;
                enYakin   = h;
            }
        }

        if (enYakin == null) return null;

        // Rotayı geri izle
        List<Hastane> rota = new ArrayList<>();
        int cur = enYakin.getId();
        while (cur != KULLANICI_ID) {
            if (cur != KULLANICI_ID) rota.add(0, graf.getHastane(cur));
            Integer prev = onceki.get(cur);
            if (prev == null) break;
            cur = prev;
        }

        return new RotaSonucu(rota, minMesafe, enYakin);
    }

    private double hesaplaKullaniciMesafe(double lat1, double lng1, double lat2, double lng2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
