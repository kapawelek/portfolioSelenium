package pl.portfolio.e2e.selenium.core.extension;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.function.Supplier;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

public class ScreenshotOnFailure implements AfterTestExecutionCallback {

    private final Supplier<WebDriver> driverSupplier;

    public ScreenshotOnFailure(Supplier<WebDriver> driverSupplier) {
        this.driverSupplier = driverSupplier;
    }

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {
        Optional<Throwable> error = context.getExecutionException();
        if (error.isEmpty()) {
            return;
        }

        WebDriver driver = driverSupplier.get();
        if (!(driver instanceof TakesScreenshot ts)) {
            return;
        }

        File src = ts.getScreenshotAs(OutputType.FILE);

        String testName = context.getRequiredTestClass().getSimpleName()
                + "_" + context.getRequiredTestMethod().getName();
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        Path screenshotsDir = Paths.get("target", "screenshots");
        Files.createDirectories(screenshotsDir);

        Path dest = screenshotsDir.resolve(testName + "_" + timestamp + ".png");
        Files.copy(src.toPath(), dest, REPLACE_EXISTING);

        System.out.println("[ScreenshotOnFailure] Saved screenshot to: " + dest.toAbsolutePath());

        byte[] bytes = Files.readAllBytes(dest);
        Allure.addAttachment("Screenshot - " + testName,
                "image/png",
                new ByteArrayInputStream(bytes),
                ".png");
    }
}
