package tr.edu.sakarya.bil002.ui.destek;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/** Senaryo boyunca kullanılan tek Chrome penceresi. Her senaryo temiz bir tarayıcıyla başlar. */
public class Tarayici {

    private WebDriver driver;

    public void ac() {
        ChromeOptions secenekler = new ChromeOptions();
        secenekler.addArguments("--window-size=1280,900");
        if (Boolean.getBoolean("headless")) {
            secenekler.addArguments("--headless=new");
        }
        driver = new ChromeDriver(secenekler);
    }

    public WebDriver driver() {
        return driver;
    }

    public void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
