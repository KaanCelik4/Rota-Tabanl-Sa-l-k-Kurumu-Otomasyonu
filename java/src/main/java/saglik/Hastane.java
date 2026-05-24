package saglik;

import java.util.List;

public class Hastane {
    private int id;
    private String ad;
    private double lat;
    private double lng;
    private String tur;           // "devlet", "ozel", "merkez"
    private List<String> uzmanlik; // ["acil", "kardiyoloji", ...]

    public Hastane(int id, String ad, double lat, double lng, String tur, List<String> uzmanlik) {
        this.id = id;
        this.ad = ad;
        this.lat = lat;
        this.lng = lng;
        this.tur = tur;
        this.uzmanlik = uzmanlik;
    }

    // Haversine formülü ile iki nokta arasındaki mesafeyi km cinsinden hesaplar
    public double mesafeHesapla(double kullaniciLat, double kullaniciLng) {
        final int R = 6371;
        double dLat = Math.toRadians(this.lat - kullaniciLat);
        double dLng = Math.toRadians(this.lng - kullaniciLng);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(kullaniciLat))
                * Math.cos(Math.toRadians(this.lat))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    public boolean uzmanlikVarMi(String uzmanlikAdi) {
        if (uzmanlikAdi == null || uzmanlikAdi.equals("hepsi")) return true;
        return uzmanlik.contains(uzmanlikAdi);
    }

    public boolean turUygunMu(String filtreTur) {
        if (filtreTur == null || filtreTur.equals("hepsi")) return true;
        return this.tur.equals(filtreTur);
    }

    // Getter'lar
    public int getId()               { return id; }
    public String getAd()            { return ad; }
    public double getLat()           { return lat; }
    public double getLng()           { return lng; }
    public String getTur()           { return tur; }
    public List<String> getUzmanlik(){ return uzmanlik; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s)", id, ad, tur);
    }
}
