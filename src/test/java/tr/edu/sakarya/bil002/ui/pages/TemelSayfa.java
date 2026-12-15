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
     * İlk tıklama sayfayı değiştirmezse (yavaş CI makinesinde görülür) tıklama JavaScript ile
     * tekrarlanır. Süre dolarsa hata mesajı, her denemenin ne olduğunu ve sayfanın o anki durumunu söyler.
     */
    protected void tiklaVeYeniSayfayiBekle(By konum) {
        sayfaYuklenmesiniBekle();
        WebElement oge = bekle.until(ExpectedConditions.elementToBeClickable(konum));
        StringBuilder gunluk = new StringBuilder();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .withMessage(() -> "Tıklama sayfayı değiştirmedi: " + konum
                        + " | denemeler: " + gunluk
                        + " | adres: " + driver.getCurrentUrl()
                        + " | yüklenme: " + yuklenmeDurumu())
                .until((ExpectedCondition<Boolean>) surucu -> tiklaVeSayfaDegistiMi(oge, gunluk));
    }

    private boolean tiklaVeSayfaDegistiMi(WebElement oge, StringBuilder gunluk) {
        boolean ilkDeneme = gunluk.length() == 0;
        try {
            if (ilkDeneme) {
                oge.click();
                gunluk.append("[tıklandı]");
            } else {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", oge);
                gunluk.append("[JS ile tıklandı]");
            }
        } catch (StaleElementReferenceException e) {
            return true;
        } catch (ElementClickInterceptedException e) {
            gunluk.append("[tıklama engellendi]");
            return false;
        }
        try {
            new WebDriverWait(driver, TIKLAMA_SONRASI_BEKLEME).until(ExpectedConditions.stalenessOf(oge));
            return true;
        } catch (TimeoutException e) {
            gunluk.append("[sayfa değişmedi]");
            return false;
        }
    }

    private void sayfaYuklenmesiniBekle() {
        bekle.until((ExpectedCondition<Boolean>) surucu -> "complete".equals(yuklenmeDurumu()));
    }

    private String yuklenmeDurumu() {
        return String.valueOf(((JavascriptExecutor) driver).executeScript("return document.readyState"));
    }

    /** Sayfanın üstündeki yeşil ya da kırmızı mesaj (kapatma işareti hariç). */
    public String bilgiMesaji() {
        return gorunenOge(BILGI_MESAJI).getText().replace("×", "").trim();
    }
}
