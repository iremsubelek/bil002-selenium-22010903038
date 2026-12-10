package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.destek.Tarayici;
import tr.edu.sakarya.bil002.ui.pages.DynamicLoadingPage;

/** dinamik_yukleme.feature adımları. */
public class DinamikYuklemeSteps {

    private final Tarayici tarayici;

    public DinamikYuklemeSteps(Tarayici tarayici) {
        this.tarayici = tarayici;
    }

    @Given("{int} numaralı dinamik yükleme sayfasındayım")
    public void dinamikYuklemeSayfasindayim(int numara) {
        sayfa().ac(numara);
    }

    @When("yüklemeyi başlatırsam")
    public void yuklemeyiBaslatirsam() {
        sayfa().yuklemeyiBaslat();
    }

    @Then("{string} yazısını görmeliyim")
    public void yaziyiGormeliyim(String beklenen) {
        assertEquals(beklenen, sayfa().sonucYazisi());
    }

    @Then("sonuç yazısı görünmemeli")
    public void sonucGorunmemeli() {
        assertFalse(sayfa().sonucGorunuyorMu(), "Yükleme başlamadan sonuç yazısı göründü");
    }

    private DynamicLoadingPage sayfa() {
        return new DynamicLoadingPage(tarayici.driver());
    }
}
