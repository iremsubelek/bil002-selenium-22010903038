package tr.edu.sakarya.bil002.ui.destek;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/** Her senaryodan önce tarayıcıyı açar, sonra kapatır. Başarısız senaryoda ekran görüntüsü alır. */
public class Kancalar {

    private static final Path KLASOR = Path.of("target", "ekran-goruntuleri");

    private final Tarayici tarayici;

    public Kancalar(Tarayici tarayici) {
        this.tarayici = tarayici;
    }

    @Before
    public void basla() {
        tarayici.ac();
    }

    @After
    public void bitir(Scenario senaryo) throws IOException {
        try {
            if (senaryo.isFailed() && tarayici.driver() != null) {
                byte[] goruntu = ((TakesScreenshot) tarayici.driver()).getScreenshotAs(OutputType.BYTES);
                senaryo.attach(goruntu, "image/png", senaryo.getName());
                Files.createDirectories(KLASOR);
                Files.write(KLASOR.resolve(UUID.randomUUID() + ".png"), goruntu);
            }
        } finally {
            tarayici.kapat();
        }
    }
}
