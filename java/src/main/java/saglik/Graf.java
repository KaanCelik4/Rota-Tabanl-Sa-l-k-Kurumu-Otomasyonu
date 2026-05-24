package saglik;

import java.util.*;

public class Graf {
    private Map<Integer, List<Kenar>> komsuListesi;
    private Map<Integer, Hastane>     hastaneler;

    public Graf() {
        this.komsuListesi = new HashMap<>();
        this.hastaneler   = new HashMap<>();
    }

    // Hastane düğümü ekle
    public void hastaneEkle(Hastane h) {
        hastaneler.put(h.getId(), h);
        komsuListesi.putIfAbsent(h.getId(), new ArrayList<>());
    }

    // Çift yönlü kenar ekle (iki hastane arasında yol)
    public void kenarEkle(int kaynakId, int hedefId) {
        Hastane kaynak = hastaneler.get(kaynakId);
        Hastane hedef  = hastaneler.get(hedefId);
        if (kaynak == null || hedef == null) return;

        double mesafe = kaynak.mesafeHesapla(hedef.getLat(), hedef.getLng());
        komsuListesi.get(kaynakId).add(new Kenar(hedefId, mesafe));
        komsuListesi.get(hedefId).add(new Kenar(kaynakId, mesafe));
    }

    public List<Kenar>        getKomsuListesi(int id) { return komsuListesi.getOrDefault(id, new ArrayList<>()); }
    public Hastane            getHastane(int id)      { return hastaneler.get(id); }
    public Collection<Hastane> tumHastaneler()        { return hastaneler.values(); }
    public int                getDugumSayisi()        { return hastaneler.size(); }
}
