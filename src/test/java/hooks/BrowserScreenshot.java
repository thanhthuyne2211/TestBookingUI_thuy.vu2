package hooks;

import com.thoughtworks.gauge.screenshot.CustomScreenshotWriter;
import driver.Browser;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/** Khi một step fail, chụp đúng cửa sổ trình duyệt và đưa vào báo cáo. */
public class BrowserScreenshot implements CustomScreenshotWriter {

    @Override
    public String takeScreenshot() {
        if (!Browser.isOpen()) {
            return "";
        }
        byte[] image = ((TakesScreenshot) Browser.driver()).getScreenshotAs(OutputType.BYTES);
        Path file = Path.of(System.getenv("gauge_screenshots_dir"), "screenshot-" + UUID.randomUUID() + ".png");
        try {
            Files.write(file, image);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return file.getFileName().toString();
    }
}
