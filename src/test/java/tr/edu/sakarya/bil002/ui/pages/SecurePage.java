package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Yalnızca giriş yapanların görebildiği sayfa: /secure */
public class SecurePage extends TemelSayfa {

    private static final By BASLIK = By.cssSelector("#content h2");
    private static final By CIKIS_DUGMESI = By.cssSelector("a[href='/logout']");

    public SecurePage(WebDriver driver) {
        super(driver);
    }

    public void ac() {
        adreseGit("/secure");
    }

    public String baslik() {
        return gorunenOge(BASLIK).getText().trim();
    }

    public void cikisYap() {
        tiklaVeYeniSayfayiBekle(CIKIS_DUGMESI);
    }
}
