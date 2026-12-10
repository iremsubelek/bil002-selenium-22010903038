# language: tr
Özellik: Giriş ve çıkış
  Kullanıcı yalnızca doğru bilgilerle güvenli sayfaya girebilmeli

  Senaryo: Doğru bilgilerle giriş yapılır
    Diyelim ki giriş sayfasındayım
    Eğer ki "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparsam
    O zaman güvenli sayfada olmalıyım
    Ve "You logged into a secure area!" mesajını görmeliyim

  Senaryo taslağı: Hatalı bilgilerle giriş yapılamaz
    Diyelim ki giriş sayfasındayım
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    O zaman giriş sayfasında kalmalıyım
    Ve "<mesaj>" mesajını görmeliyim

    Örnekler: yanlış şifre, yanlış ad, boş ad, boş şifre, ad ile şifrenin yeri karışmış
      | kullanici            | sifre                | mesaj                     |
      | tomsmith             | 12345                | Your password is invalid! |
      | irem                 | SuperSecretPassword! | Your username is invalid! |
      |                      | SuperSecretPassword! | Your username is invalid! |
      | tomsmith             |                      | Your password is invalid! |
      | SuperSecretPassword! | tomsmith             | Your username is invalid! |

  Senaryo: Giriş yapan kullanıcı çıkış yapabilir
    Diyelim ki giriş sayfasındayım
    Ve "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparsam
    Eğer ki çıkış yaparsam
    O zaman giriş sayfasında kalmalıyım
    Ve "You logged out of the secure area!" mesajını görmeliyim

  Senaryo: Giriş yapmadan güvenli sayfa açılamaz
    Eğer ki giriş yapmadan güvenli sayfanın adresini açarsam
    O zaman giriş sayfasında kalmalıyım
    Ve "You must login to view the secure area!" mesajını görmeliyim
