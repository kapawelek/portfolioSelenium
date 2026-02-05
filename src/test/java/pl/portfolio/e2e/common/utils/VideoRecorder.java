package pl.portfolio.e2e.common.utils;

import org.monte.media.Format;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import static org.monte.media.AudioFormatKeys.EncodingKey;
import static org.monte.media.AudioFormatKeys.FrameRateKey;
import static org.monte.media.AudioFormatKeys.KeyFrameIntervalKey;
import static org.monte.media.AudioFormatKeys.MIME_AVI;
import static org.monte.media.AudioFormatKeys.MediaTypeKey;
import static org.monte.media.VideoFormatKeys.*;
import static pl.portfolio.e2e.selenium.core.BaseTest.log;

public class VideoRecorder {

    private ScreenRecorder screenRecorder;
    private final String targetFolder = "target/videos";

    public void start() throws IOException, AWTException {
        File file = new File(targetFolder);
        log.info("Started video recording: {}", file.getName());
        if (!file.exists()) {
            file.mkdirs();
        }

        GraphicsConfiguration gc = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice()
                .getDefaultConfiguration();

        screenRecorder = new ScreenRecorder(gc,
                gc.getBounds(),
                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        DepthKey, 24, FrameRateKey, Rational.valueOf(15),
                        QualityKey, 1.0f,
                        KeyFrameIntervalKey, 15 * 60),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black",
                        FrameRateKey, Rational.valueOf(30)),
                null,
                file);

        screenRecorder.start();
    }

    public File stopAndSave(String fileName) throws IOException {
        if (screenRecorder != null) {
            screenRecorder.stop();
            java.util.List<File> createdMovieFiles = screenRecorder.getCreatedMovieFiles();
            if (!createdMovieFiles.isEmpty()) {
                File lastFile = createdMovieFiles.get(0);
                File newFile = new File(targetFolder + File.separator + fileName + ".avi");

                if (newFile.exists()) {
                    newFile.delete();
                }
                lastFile.renameTo(newFile);
                log.info("Stopped video recording: {}", newFile.getAbsolutePath());
                return newFile;
            }
        }
        return null;
    }
}