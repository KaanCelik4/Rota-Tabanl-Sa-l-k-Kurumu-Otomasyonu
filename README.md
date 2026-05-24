🏥 Rota Tabanlı Sağlık Kurumu Otomasyonu

İstanbul Anadolu Yakası'ndaki sağlık kurumları üzerinde Graf veri yapısı ve Dijkstra algoritması kullanarak kullanıcının konumundan en yakın uygun sağlık kurumunu bulan otomasyon sistemi.


📌 Proje Hakkında
Bu proje, Veri Yapıları dersi kapsamında geliştirilmiştir. Temel amaç; gerçek dünya problemini (acil durumlarda en yakın sağlık kurumuna ulaşma) veri yapıları ve algoritmalar ile modellemektir.
Sistem, İstanbul Anadolu Yakası'ndaki 14 sağlık kurumunu bir ağırlıklı graf üzerinde temsil eder. Kullanıcı harita üzerinde bir konum seçtiğinde, Dijkstra algoritması çalışarak filtrelere (kurum türü, uzmanlık alanı) uyan en yakın kurumu ve rotayı hesaplar.

🗂️ Proje Yapısı
saglik-rota-projesi/
│
├── web/
│   └── index.html              # Etkileşimli web arayüzü (tek dosya, offline çalışır)
│
├── java/
│   └── src/main/java/saglik/
│       ├── Hastane.java        # Düğüm modeli — Haversine mesafe hesabı
│       ├── Kenar.java          # Ağırlıklı graf kenarı
│       ├── Graf.java           # Komşuluk listesi (Adjacency List)
│       ├── Dijkstra.java       # Dijkstra algoritması ve rota geri izleme
│       ├── VeriYukleyici.java  # Anadolu Yakası sağlık kurumu verileri
│       └── Main.java           # Konsol uygulaması — giriş noktası
│
└── README.md

🚀 Kurulum ve Çalıştırma
Web Arayüzü
Herhangi bir kurulum gerektirmez. web/index.html dosyasını tarayıcıda açmanız yeterlidir.
Java Konsol Uygulaması
Gereksinim: Java 11 veya üzeri
bashcd java/src/main/java
javac saglik/*.java
java saglik.Main

📐 Veri Yapıları ve Algoritma
YapıKullanımGraf (Adjacency List)Hastaneler arası yol ağıHashMapDüğüm ve mesafe erişimi O(1)PriorityQueue (Min-Heap)Dijkstra'da en küçük mesafeli düğümü seçmekArrayListKomşu listesi ve rota geri izleme
Zaman karmaşıklığı: O((V + E) log V) — Alan karmaşıklığı: O(V + E)
İki koordinat arasındaki gerçek mesafeyi hesaplamak için Haversine formülü kullanılmıştır.

🗺️ Sağlık Kurumları (14 Kurum)
KurumİlçeTürUzmanlıkKartal EAHKartalDevletAcil, Ortopedi, Kardiyoloji, Çocuk, KadınGöztepe Şehir HastanesiGöztepeDevletAcil, Kardiyoloji, Ortopedi, Kadın, ÇocukÜmraniye EAHÜmraniyeDevletAcil, Kardiyoloji, Çocuk, KadınPendik EAHPendikDevletAcil, Ortopedi, Kadın, ÇocukAcıbadem KadıköyKadıköyÖzelKardiyoloji, Ortopedi, Kadın, ÇocukAcıbadem ÜsküdarÜsküdarÖzelKardiyoloji, Acil, OrtopediMedicana AtaşehirAtaşehirÖzelKardiyoloji, Ortopedi, KadınMedical Park KadıköyKadıköyÖzelAcil, Çocuk, KadınMaltepe Devlet H.MaltepeDevletAcil, Ortopedi, ÇocukSultanbeyli Devlet H.SultanbeyliDevletAcil, Çocuk, KadınKadıköy Sağlık MerkeziKadıköyMerkezÇocuk, KadınAtaşehir Sağlık MerkeziAtaşehirMerkezÇocuk, Kadın, OrtopediTuzla Devlet H.TuzlaDevletAcil, Ortopedi, ÇocukSancaktepe Şehir H.SancaktepeDevletAcil, Kardiyoloji, Ortopedi, Kadın, Çocuk

🖥️ Arayüz Özellikleri

Etkileşimli SVG harita üzerinde konum seçimi
Kurum türü ve uzmanlık alanına göre anlık filtreleme
Kullanıcı konumundan en yakın kuruma otomatik rota çizimi
Mesafe (km), tahmini süre ve kurum detayları
Tam offline çalışma — internet bağlantısı gerektirmez


👥 Proje Bilgileri
Ders: Veri Yapıları | Konu: Rota Tabanlı Sağlık Kurumu Otomasyonu | Bölge: İstanbul Anadolu Yakası
