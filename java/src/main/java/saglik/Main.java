package saglik;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║   Rota Tabanlı Sağlık Kurumu Otomasyonu              ║");
        System.out.println("║   İstanbul Anadolu Yakası — Dijkstra Algoritması     ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        // Graf ve Dijkstra nesnelerini oluştur
        Graf     graf     = VeriYukleyici.grafOlustur();
        Dijkstra dijkstra = new Dijkstra(graf);
        Scanner  scanner  = new Scanner(System.in);

        System.out.println("Mevcut sağlık kurumları:");
        System.out.println("─────────────────────────────────────────────────────");
        for (Hastane h : graf.tumHastaneler()) {
            System.out.printf("  %s | Tür: %-8s | Uzmanlık: %s%n",
                h, h.getTur(), h.getUzmanlik());
        }
        System.out.println("─────────────────────────────────────────────────────\n");

        while (true) {
            System.out.println("Konumunuzu girin (veya 'q' yazarak çıkın):");

            System.out.print("  Enlem (lat)  [örn. 40.9500]: ");
            String latStr = scanner.nextLine().trim();
            if (latStr.equalsIgnoreCase("q")) break;

            System.out.print("  Boylam (lng) [örn. 29.1000]: ");
            String lngStr = scanner.nextLine().trim();

            double lat, lng;
            try {
                lat = Double.parseDouble(latStr);
                lng = Double.parseDouble(lngStr);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Geçersiz koordinat. Tekrar deneyin.\n");
                continue;
            }

            System.out.print("  Kurum türü (hepsi/devlet/ozel/merkez) [Enter=hepsi]: ");
            String tur = scanner.nextLine().trim();
            if (tur.isEmpty()) tur = "hepsi";

            System.out.print("  Uzmanlık    (hepsi/acil/kardiyoloji/ortopedi/cocuk/kadin) [Enter=hepsi]: ");
            String uzmanlik = scanner.nextLine().trim();
            if (uzmanlik.isEmpty()) uzmanlik = "hepsi";

            System.out.println();
            Dijkstra.RotaSonucu sonuc = dijkstra.enYakiniBul(lat, lng, tur, uzmanlik);

            if (sonuc == null) {
                System.out.println("  ⚠ Filtreye uygun kurum bulunamadı.\n");
            } else {
                System.out.println(sonuc);
                System.out.println();
            }

            System.out.println("─────────────────────────────────────────────────────\n");
        }

        System.out.println("Program sonlandırıldı.");
        scanner.close();
    }
}
