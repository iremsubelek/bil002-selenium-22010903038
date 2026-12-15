package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Bütün sayfa sınıflarının ortak özellikleri: adres açma, bekleme ve bilgi mesajı. */
public abstract class TemelSayfa {

    private static final String ADRES = System.getProperty("baseUrl", "https://the-internet.herokuapp.com");
    private static final By BILGI_MESAJI = By.id("flash");
    private static final Duration TIKLAMA_SONRASI_BEKLEME = Duration.ofSeconds(4);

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

    /**
     * Öğeye tıklar ve eski sayfa kaybolana kadar bekler; böylece eski sayfadaki mesaj okunmaz.
     * Sayfa tam yüklenmeden yapılan tıklama (yavaş CI makinesinde görülür) işlemeyebilir; bu yüzden
     * önce sayfanın yüklenmesi beklenir, tıklama sayfayı değiştirmezse kısa bir süre sonra tekrarlanır.
     */
    protected void tiklaVeYeniSayfayiBekle(By konum) {
        sayfaYuklenmesiniBekle();
        WebElement oge = bekle.until(ExpectedConditions.elementToBeClickable(konum));
        bekle.until((ExpectedCondition<Boolean>) surucu -> tiklaVeSayfaDegistiMi(oge));
    }

    private boolean tiklaVeSayfaDegistiMi(WebElement oge) {
        try {
            oge.click();
        } catch (StaleElementReferenceException e) {
            return true;
        } catch (ElementClickInterceptedException e) {
            return false;
        }
        try {
            new WebDriverWait(driver, TIKLAMA_SONRASI_BEKLEME).until(ExpectedConditions.stalenessOf(oge));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void sayfaYuklenmesiniBekle() {
        bekle.until((ExpectedCondition<Boolean>) surucu -> "complete".equals(
                ((JavascriptExecutor) surucu).executeScript("return document.readyState")));
    }

    /** Sayfanın üstündeki yeşil ya da kırmızı mesaj (kapatma işareti hariç). */
    public String bilgiMesaji() {
        return gorunenOge(BILGI_MESAJI).getText().replace("×", "").trim();
    }
}
