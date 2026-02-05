package pl.portfolio.e2e.selenium.core.extension;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import pl.portfolio.e2e.common.utils.VideoRecorder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class VideoExtension implements BeforeEachCallback, AfterEachCallback {

    private final VideoRecorder recorder = new VideoRecorder();

    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        recorder.start();
    }

    @Override
    public void afterEach(ExtensionContext context) throws Exception {
        String fileName = context.getDisplayName().replaceAll("[^a-zA-Z0-9.-]", "_");
        File videoFile = recorder.stopAndSave(fileName);

        boolean testFailed = context.getExecutionException().isPresent();

        if (videoFile != null) {
            if (testFailed) {
                try {
                    Allure.addAttachment("Video Recording", "video/avi", Files.newInputStream(videoFile.toPath()), "avi");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                videoFile.delete();
            }
        }
    }
}