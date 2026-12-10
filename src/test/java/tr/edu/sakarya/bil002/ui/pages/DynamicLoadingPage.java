package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Sonucu birkaç saniye sonra gösteren sayfalar: /dynamic_loading/1 ve /dynamic_loading/2 */
public class DynamicLoadingPage extends TemelSayfa {

    private static final By BASLAT_DUGMESI = By.cssSelector("#start button");
    private static final By SONUC = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public void ac(int numara) {
        adreseGit("/dynamic_loading/" + numara);
        gorunenOge(BASLAT_DUGMESI);
    }

    public void yuklemeyiBaslat() {
        gorunenOge(BASLAT_DUGMESI).click();
    }

    /** Yazı görünür olana kadar bekler; sabit süre beklemez. */
    public String sonucYazisi() {
        return gorunenOge(SONUC).getText();
    }

    public boolean sonucGorunuyorMu() {
        return driver.findElements(SONUC).stream().anyMatch(WebElement::isDisplayed);
    }
}
