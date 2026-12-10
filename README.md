# BIL 002 Kısım 2: Selenium + Cucumber ile Web Otomasyonu

Öğrenci: İrem Belek, 22010903038
Kısım 1 reposu: https://github.com/iremsubelek/bil002-bankaccount-22010903038

## Test edilen site

https://the-internet.herokuapp.com

Otomasyon öğrenmek için hazırlanmış, herkese açık bir deneme sitesidir. Reklam, CAPTCHA ve gerçek ödeme
içermez; bu yüzden testler kararlı çalışır. Yalnızca sitenin kendi sayfasında yazan demo hesabı kullanılır.

## Test edilen akışlar

| Feature dosyası | Senaryo | Çalışan test | İçerik |
|---|---|---|---|
| `giris.feature` | 4 | 8 | Doğru giriş, hatalı ve boş bilgiler, çıkış, izinsiz erişim |
| `dinamik_yukleme.feature` | 2 | 3 | Birkaç saniye sonra görünen yazı |
| `oge_ekleme.feature` | 2 | 3 | Öğe ekleme ve silme |

## Çalıştırma

Gerekenler: Java 17 veya üstü, Maven, Google Chrome. Sürücüyü Selenium Manager kendisi indirir.

```bash
mvn test                      # tarayıcı penceresi açılarak
mvn test "-Dheadless=true"    # pencere açılmadan
```

Rapor: `target/cucumber-report.html`. Başarısız senaryoların ekran görüntüleri: `target/ekran-goruntuleri/`.

## Yapı

```
src/test/java/tr/edu/sakarya/bil002/ui/
├── pages/      Sayfa sınıfları (Page Object Model): öğeler ve eylemler
├── stepdefs/   Gherkin adımları; öğe aramaz, sayfa metotlarını çağırır
├── destek/     Tarayıcıyı açma, kapatma ve ekran görüntüsü
└── runner/     CucumberTestRunner
src/test/resources/features/   Türkçe senaryolar
```

Beklemeler `WebDriverWait` ile yapılır, `Thread.sleep` kullanılmaz.
