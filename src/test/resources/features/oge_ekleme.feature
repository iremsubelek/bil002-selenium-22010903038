# language: tr
Özellik: Öğe ekleme ve silme
  Kullanıcı sayfaya öğe ekleyip silebilmeli, sayfada doğru sayıda öğe kalmalı

  Senaryo: Sayfa ilk açıldığında öğe yoktur
    Diyelim ki öğe ekleme sayfasındayım
    O zaman sayfada 0 öğe kalmalı

  Senaryo taslağı: Eklenen öğelerden bazıları silinir
    Diyelim ki öğe ekleme sayfasındayım
    Eğer ki <eklenen> öğe eklersem
    Ve <silinen> öğe silersem
    O zaman sayfada <kalan> öğe kalmalı

    Örnekler:
      | eklenen | silinen | kalan |
      | 3       | 1       | 2     |
      | 2       | 2       | 0     |
