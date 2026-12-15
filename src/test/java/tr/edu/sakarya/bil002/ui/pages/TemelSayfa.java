package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Bütün sayfa sınıflarının ortak özellikleri: adres açma, bekleme ve bilgi mesajı. */
public abstract class TemelSayfa {

    private static final String ADRES = System.getProperty("baseUrl", "https://the-internet.herokuapp.com");
    private static final By BILGI_MESAJI = By.id("flash");
    private static final By SAYFA_KOKU = By.tagName("html");
    private static final Duration TIKLAMA_SONRASI_BEKLEME = Duration.ofSeconds(4);
    /** Chrome, sayfa değişirken eski öğeyi sorgularsak "stale" yerine bu cümleyle hata verebiliyor. */
    private static final String BELGE_DEGISTI_IPUCU = "does not belong to the document";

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
     * Öğeye tıklar ve eski sayfa gidene kadar bekler; böylece eski sayfadaki mesaj okunmaz.
     * "Sayfa gitti mi" sorusu, tıklamadan önce alınan sayfa kökünün (html) eskimesiyle anlaşılır.
     * Her denemede öğe yeniden aranır; ilk tıklama sayfayı değiştirmezse sonrakiler JavaScript ile
     * yapılır. Süre dolarsa hata mesajı denemeleri ve sayfanın o anki durumunu yazar.
     */
    protected void tiklaVeYeniSayfayiBekle(By konum) {
        sayfaYuklenmesiniBekle();
        WebElement eskiSayfa = driver.findElement(SAYFA_KOKU);
        StringBuilder gunluk = new StringBuilder();
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .withMessage(() -> "Tıklama sayfayı değiştirmedi: " + konum
                        + " | denemeler: " + gunluk
                        + " | adres: " + driver.getCurrentUrl()
                        + " | yüklenme: " + yuklenmeDurumu())
                .until((ExpectedCondition<Boolean>) surucu -> tiklamaDenemesi(konum, eskiSayfa, gunluk));
    }

    private boolean tiklamaDenemesi(By konum, WebElement eskiSayfa, StringBuilder gunluk) {
        if (eskidiMi(eskiSayfa)) {
            return true;
        }
        boolean ilkDeneme = gunluk.length() == 0;
        try {
            WebElement oge = driver.findElement(konum);
            if (!oge.isDisplayed() || !oge.isEnabled()) {
                gunluk.append("[öğe hazır değil]");
                return false;
            }
            if (ilkDeneme) {
                oge.click();
                gunluk.append("[tıklandı]");
            } else {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", oge);
                gunluk.append("[JS ile tıklandı]");
            }
        } catch (ElementClickInterceptedException e) {
            gunluk.append("[tıklama engellendi]");
            return false;
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            gunluk.append("[").append(e.getClass().getSimpleName()).append("]");
        } catch (WebDriverException e) {
            if (!belgeDegisiyor(e)) {
                throw e;
            }
            gunluk.append("[sayfa değişirken öğe okunamadı]");
        }
        return sayfaDegistiMi(eskiSayfa);
    }

    private boolean sayfaDegistiMi(WebElement eskiSayfa) {
        try {
            return new WebDriverWait(driver, TIKLAMA_SONRASI_BEKLEME)
                    .until((ExpectedCondition<Boolean>) surucu -> eskidiMi(eskiSayfa));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Öğe artık sayfada değilse true döner (sayfa değişmiştir). */
    private boolean eskidiMi(WebElement oge) {
        try {
            oge.isEnabled();
            return false;
        } catch (StaleElementReferenceException e) {
            return true;
        } catch (WebDriverException e) {
            if (belgeDegisiyor(e)) {
                return true;
            }
            throw e;
        }
    }

    private boolean belgeDegisiyor(WebDriverException e) {
        String mesaj = e.getMessage();
        return mesaj != null && mesaj.contains(BELGE_DEGISTI_IPUCU);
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
