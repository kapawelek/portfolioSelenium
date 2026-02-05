package pl.portfolio.e2e.selenium.core;

import io.qameta.allure.Epic;
import io.qameta.allure.junit5.AllureJunit5;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.portfolio.e2e.common.config.TestConfig;
import pl.portfolio.e2e.selenium.core.extension.ScreenshotOnFailure;
import pl.portfolio.e2e.selenium.core.extension.VideoExtension;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

@Epic("Portfolio – Petclinic E2E")
@ExtendWith(AllureJunit5.class)
@ExtendWith(VideoExtension.class)
public abstract class BaseTest {

    public static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected final String baseUrl = TestConfig.baseUrl();

    private static final AtomicBoolean isCleaned = new AtomicBoolean(false);

    @RegisterExtension
    final ScreenshotOnFailure screenshotOnFailure = new ScreenshotOnFailure(() -> driver);

    @BeforeAll
    static void cleanArtifacts() {
        if (!isCleaned.getAndSet(true)) {
            try {
                File screenshotsDir = new File("target/screenshots");
                File videosDir = new File("target/videos");

                if (screenshotsDir.exists()) {
                    FileUtils.cleanDirectory(screenshotsDir);
                    log.info("Cleaned screenshots directory.");
                }
                if (videosDir.exists()) {
                    FileUtils.cleanDirectory(videosDir);
                    log.info("Cleaned videos directory.");
                }
            } catch (IOException e) {
                log.error("Failed to clean artifacts directories", e);
            }
        }
    }

    @BeforeEach
    void setUpDriver() {
        log.info("Starting test setup...");
        driver = DriverFactory.createChrome();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(TestConfig.baseUrl());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            log.info("Driver closed.");
        }
    }

    protected String getCurrentPath() {
        String current = driver.getCurrentUrl();
        try {
            return URI.create(Objects.requireNonNull(current)).getPath();
        } catch (Exception e) {
            return current;
        }
    }
}