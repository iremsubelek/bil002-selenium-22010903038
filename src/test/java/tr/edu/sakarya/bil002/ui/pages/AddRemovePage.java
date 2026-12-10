package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Öğe ekleme ve silme sayfası: /add_remove_elements/ */
public class AddRemovePage extends TemelSayfa {

    private static final By EKLE_DUGMESI = By.cssSelector("button[onclick='addElement()']");
    private static final By OGELER = By.cssSelector("#elements button");

    public AddRemovePage(WebDriver driver) {
        super(driver);
    }

    public void ac() {
        adreseGit("/add_remove_elements/");
        gorunenOge(EKLE_DUGMESI);
    }

    public void ogeEkle() {
        int onceki = ogeSayisi();
        gorunenOge(EKLE_DUGMESI).click();
        bekle.until(ExpectedConditions.numberOfElementsToBe(OGELER, onceki + 1));
    }

    public void ogeSil() {
        int onceki = ogeSayisi();
        gorunenOge(OGELER).click();
        bekle.until(ExpectedConditions.numberOfElementsToBe(OGELER, onceki - 1));
    }

    public int ogeSayisi() {
        return driver.findElements(OGELER).size();
    }
}
