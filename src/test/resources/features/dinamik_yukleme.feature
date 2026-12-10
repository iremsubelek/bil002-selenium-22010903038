# language: tr
Özellik: Dinamik yükleme
  Sonuç yazısı, yükleme başlatıldıktan birkaç saniye sonra görünmeli

  Senaryo taslağı: Yükleme bitince sonuç yazısı görünür
    Diyelim ki <sayfa> numaralı dinamik yükleme sayfasındayım
    Eğer ki yüklemeyi başlatırsam
    O zaman "Hello World!" yazısını görmeliyim

    Örnekler: 1 gizli öğeyi gösterir, 2 öğeyi sonradan oluşturur
      | sayfa |
      | 1     |
      | 2     |

  Senaryo: Yükleme başlatılmadan sonuç yazısı görünmez
    Diyelim ki 1 numaralı dinamik yükleme sayfasındayım
    O zaman sonuç yazısı görünmemeli
