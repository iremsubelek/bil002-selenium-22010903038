package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.destek.Tarayici;
import tr.edu.sakarya.bil002.ui.pages.AddRemovePage;

/** oge_ekleme.feature adımları. */
public class OgeEklemeSteps {

    private final Tarayici tarayici;

    public OgeEklemeSteps(Tarayici tarayici) {
        this.tarayici = tarayici;
    }

    @Given("öğe ekleme sayfasındayım")
    public void ogeEklemeSayfasindayim() {
        sayfa().ac();
    }

    @When("{int} öğe eklersem")
    public void ogeEklersem(int adet) {
        for (int i = 0; i < adet; i++) {
            sayfa().ogeEkle();
        }
    }

    @When("{int} öğe silersem")
    public void ogeSilersem(int adet) {
        for (int i = 0; i < adet; i++) {
            sayfa().ogeSil();
        }
    }

    @Then("sayfada {int} öğe kalmalı")
    public void ogeKalmali(int beklenen) {
        assertEquals(beklenen, sayfa().ogeSayisi());
    }

    private AddRemovePage sayfa() {
        return new AddRemovePage(tarayici.driver());
    }
}
