package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.destek.Tarayici;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.SecurePage;

/** giris.feature adımları. Öğe arama işi burada değil, sayfa sınıflarındadır. */
public class GirisSteps {

    private final Tarayici tarayici;

    public GirisSteps(Tarayici tarayici) {
        this.tarayici = tarayici;
    }

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        girisSayfasi().ac();
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void girisYaparsam(String kullaniciAdi, String sifre) {
        girisSayfasi().girisYap(kullaniciAdi, sifre);
    }

    @When("çıkış yaparsam")
    public void cikisYaparsam() {
        guvenliSayfa().cikisYap();
    }

    @When("giriş yapmadan güvenli sayfanın adresini açarsam")
    public void guvenliSayfayiAcarsam() {
        guvenliSayfa().ac();
    }

    @Then("güvenli sayfada olmalıyım")
    public void guvenliSayfadaOlmaliyim() {
        assertEquals("Secure Area", guvenliSayfa().baslik());
    }

    @Then("giriş sayfasında kalmalıyım")
    public void girisSayfasindaKalmaliyim() {
        assertTrue(girisSayfasi().formGorunuyorMu(), "Giriş formu görünmüyor");
    }

    @Then("{string} mesajını görmeliyim")
    public void mesajiGormeliyim(String beklenen) {
        assertEquals(beklenen, girisSayfasi().bilgiMesaji());
    }

    private LoginPage girisSayfasi() {
        return new LoginPage(tarayici.driver());
    }

    private SecurePage guvenliSayfa() {
        return new SecurePage(tarayici.driver());
    }
}
