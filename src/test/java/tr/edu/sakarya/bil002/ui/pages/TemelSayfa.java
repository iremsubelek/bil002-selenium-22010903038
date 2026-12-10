package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Bütün sayfa sınıflarının ortak özellikleri: adres açma, bekleme ve bilgi mesajı. */
public abstract class TemelSayfa {

    private static final String ADRES = System.getProperty("baseUrl", "https://the-internet.herokuapp.com");
    private static final By BILGI_MESAJI = By.id("flash");

    protected final WebDriver driver;
    protected final WebDriverWait bekle;

    protected TemelSayfa(WebDriver driver) {
        this.driver = driver;
        this.bekle = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void adreseGit(String yol) {
        driver.get(ADRES + yol);
    }

    protected WebElement gorunenOge(By konum) {
        return bekle.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    /** Öğeye tıklar ve eski sayfa kaybolana kadar bekler; böylece eski sayfadaki mesaj okunmaz. */
    protected void tiklaVeYeniSayfayiBekle(By konum) {
        WebElement oge = bekle.until(ExpectedConditions.elementToBeClickable(konum));
        oge.click();
        bekle.until(ExpectedConditions.stalenessOf(oge));
    }

    /** Sayfanın üstündeki yeşil ya da kırmızı mesaj (kapatma işareti hariç). */
    public String bilgiMesaji() {
        return gorunenOge(BILGI_MESAJI).getText().replace("×", "").trim();
    }
}
