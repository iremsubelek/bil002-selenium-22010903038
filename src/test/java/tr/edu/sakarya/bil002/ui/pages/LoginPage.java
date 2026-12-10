package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Giriş sayfası: /login */
public class LoginPage extends TemelSayfa {

    private static final By FORM = By.cssSelector("form#login");
    private static final By KULLANICI_ADI = By.cssSelector("form#login input#username");
    private static final By SIFRE = By.cssSelector("form#login input#password");
    private static final By GIRIS_DUGMESI = By.cssSelector("form#login button[type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void ac() {
        adreseGit("/login");
        gorunenOge(FORM);
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        gorunenOge(KULLANICI_ADI).sendKeys(kullaniciAdi);
        gorunenOge(SIFRE).sendKeys(sifre);
        tiklaVeYeniSayfayiBekle(GIRIS_DUGMESI);
    }

    public boolean formGorunuyorMu() {
        return gorunenOge(FORM).isDisplayed();
    }
}
